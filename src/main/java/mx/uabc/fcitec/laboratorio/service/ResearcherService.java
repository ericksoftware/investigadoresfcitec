package mx.uabc.fcitec.laboratorio.service;

import mx.uabc.fcitec.laboratorio.entity.Publication;
import mx.uabc.fcitec.laboratorio.entity.Researcher;
import mx.uabc.fcitec.laboratorio.entity.SocialLink;
import mx.uabc.fcitec.laboratorio.repository.PublicationRepository;
import mx.uabc.fcitec.laboratorio.repository.ResearcherRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
public class ResearcherService {

    public static final String TEMPORARY_PASSWORD = "CambioUABC2026!";

    private static final Set<String> ALLOWED_IMAGE_EXTENSIONS = Set.of("jpg", "jpeg", "png", "webp");

    private final ResearcherRepository researcherRepository;
    private final PublicationRepository publicationRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final Path uploadRoot;

    public ResearcherService(ResearcherRepository researcherRepository,
                             PublicationRepository publicationRepository,
                             @Value("${app.upload.dir:uploads}") String uploadDir) {
        this.researcherRepository = researcherRepository;
        this.publicationRepository = publicationRepository;
        this.uploadRoot = Paths.get(uploadDir).toAbsolutePath().normalize();
    }

    @Transactional(readOnly = true)
    public List<Researcher> findAllResearchers() {
        return researcherRepository.findAllByOrderByIdAsc();
    }

    @Transactional(readOnly = true)
    public List<Publication> findRecentPublications() {
        return publicationRepository.findTop8ByOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public Researcher findResearcherOrThrow(Long id) {
        return researcherRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No se encontró el investigador."));
    }

    @Transactional(readOnly = true)
    public Optional<Researcher> authenticate(String email, String password) {
        return researcherRepository.findByEmailIgnoreCase(clean(email))
                .filter(researcher -> passwordEncoder.matches(password, researcher.getPasswordHash()));
    }

    @Transactional
    public void updateProfile(Long researcherId,
                              String name,
                              String roleDescription,
                              String researchLines,
                              MultipartFile photoFile,
                              MultipartFile bannerFile,
                              String bio) {
        Researcher researcher = findResearcherOrThrow(researcherId);
        researcher.setName(clean(name));
        researcher.setInitials(buildInitials(name));
        researcher.setRoleDescription(clean(roleDescription));
        researcher.setResearchLines(clean(researchLines));
        researcher.setBio(clean(bio));

        String photoPath = storeImageIfPresent(photoFile, "profile");
        if (!photoPath.isBlank()) {
            deleteStoredImage(researcher.getPhotoUrl());
            researcher.setPhotoUrl(photoPath);
        }

        String bannerPath = storeImageIfPresent(bannerFile, "banner");
        if (!bannerPath.isBlank()) {
            deleteStoredImage(researcher.getBannerUrl());
            researcher.setBannerUrl(bannerPath);
        }
    }


    @Transactional
    public void deleteProfilePhoto(Long researcherId) {
        Researcher researcher = findResearcherOrThrow(researcherId);
        deleteStoredImage(researcher.getPhotoUrl());
        researcher.setPhotoUrl("");
    }

    @Transactional
    public void deleteProfileBanner(Long researcherId) {
        Researcher researcher = findResearcherOrThrow(researcherId);
        deleteStoredImage(researcher.getBannerUrl());
        researcher.setBannerUrl("");
    }

    @Transactional
    public void updateStats(Long researcherId,
                            String publications,
                            String projects,
                            String thesis,
                            String sitePapers,
                            String jcr) {
        Researcher researcher = findResearcherOrThrow(researcherId);
        researcher.setStatPublications(clean(publications));
        researcher.setStatProjects(clean(projects));
        researcher.setStatThesis(clean(thesis));
        researcher.setStatSitePapers(clean(sitePapers));
        researcher.setStatJcr(clean(jcr));
    }

    @Transactional
    public void changePassword(Long researcherId, String currentPassword, String newPassword, String confirmPassword) {
        Researcher researcher = findResearcherOrThrow(researcherId);

        if (!passwordEncoder.matches(clean(currentPassword), researcher.getPasswordHash())) {
            throw new IllegalArgumentException("La contraseña actual no es correcta.");
        }

        String cleanNewPassword = clean(newPassword);
        String cleanConfirmPassword = clean(confirmPassword);

        if (cleanNewPassword.length() < 8) {
            throw new IllegalArgumentException("La nueva contraseña debe tener al menos 8 caracteres.");
        }

        if (!cleanNewPassword.equals(cleanConfirmPassword)) {
            throw new IllegalArgumentException("La confirmación de contraseña no coincide.");
        }

        if (passwordEncoder.matches(cleanNewPassword, researcher.getPasswordHash())) {
            throw new IllegalArgumentException("La nueva contraseña debe ser diferente a la actual.");
        }

        researcher.setPasswordHash(passwordEncoder.encode(cleanNewPassword));
        researcher.setPasswordChangeRequired(false);
    }

    @Transactional
    public void replaceSocialLinks(Long researcherId, List<String> socialNames, List<String> socialUrls) {
        Researcher researcher = findResearcherOrThrow(researcherId);
        researcher.getSocialLinks().clear();

        int max = Math.min(safeList(socialNames).size(), safeList(socialUrls).size());
        int sortOrder = 0;
        for (int i = 0; i < max; i++) {
            String name = clean(socialNames.get(i));
            String url = clean(socialUrls.get(i));
            if (name.isBlank() || url.isBlank()) {
                continue;
            }

            SocialLink socialLink = new SocialLink();
            socialLink.setName(name);
            socialLink.setUrl(url);
            socialLink.setSortOrder(sortOrder++);
            researcher.addSocialLink(socialLink);
        }
    }

    @Transactional
    public void savePublication(Long researcherId, Long publicationId, String title, String link) {
        Researcher researcher = findResearcherOrThrow(researcherId);
        if (publicationId != null) {
            Publication publication = publicationRepository.findByIdAndResearcherId(publicationId, researcherId)
                    .orElseThrow(() -> new IllegalArgumentException("No se encontró la publicación."));
            publication.setTitle(clean(title));
            publication.setLink(clean(link));
            return;
        }

        List<Publication> currentPublications = publicationRepository.findByResearcherIdOrderBySortOrderAscCreatedAtDesc(researcherId);
        for (Publication publication : currentPublications) {
            publication.setSortOrder(publication.getSortOrder() + 1);
        }

        Publication publication = new Publication();
        publication.setTitle(clean(title));
        publication.setLink(clean(link));
        publication.setSortOrder(0);
        publication.setCreatedAt(LocalDateTime.now());
        researcher.addPublication(publication);
        syncSitePapers(researcher);
    }

    @Transactional
    public void deletePublication(Long researcherId, Long publicationId) {
        Publication publication = publicationRepository.findByIdAndResearcherId(publicationId, researcherId)
                .orElseThrow(() -> new IllegalArgumentException("No se encontró la publicación."));
        Researcher researcher = findResearcherOrThrow(researcherId);
        researcher.getPublications().removeIf(item -> item.getId().equals(publicationId));
        publicationRepository.delete(publication);
        normalizePublicationOrder(researcherId);
        syncSitePapers(researcher);
    }

    @Transactional
    public void movePublication(Long researcherId, Long publicationId, int direction) {
        List<Publication> publications = publicationRepository.findByResearcherIdOrderBySortOrderAscCreatedAtDesc(researcherId);
        int currentIndex = -1;
        for (int i = 0; i < publications.size(); i++) {
            if (publications.get(i).getId().equals(publicationId)) {
                currentIndex = i;
                break;
            }
        }

        int targetIndex = currentIndex + direction;
        if (currentIndex < 0 || targetIndex < 0 || targetIndex >= publications.size()) {
            return;
        }

        Publication current = publications.get(currentIndex);
        Publication target = publications.get(targetIndex);
        Integer currentOrder = current.getSortOrder();
        current.setSortOrder(target.getSortOrder());
        target.setSortOrder(currentOrder);
    }

    @Transactional
    public void ensureInitialResearchers() {
        createInstitutionalAccountIfMissing(
                "jimenez.samantha@uabc.edu.mx",
                "Dra. Samantha Jiménez Calleros"
        );
        createInstitutionalAccountIfMissing(
                "camilo.caraveo@uabc.edu.mx",
                "Dr. Camilo Caraveo Mena"
        );
        createInstitutionalAccountIfMissing(
                "leticia.cervantes.huerta@uabc.edu.mx",
                "Dra. Leticia Cervantes Huerta"
        );
    }

    private void createInstitutionalAccountIfMissing(String email, String name) {
        if (researcherRepository.findByEmailIgnoreCase(email).isPresent()) {
            return;
        }

        Researcher researcher = new Researcher();
        researcher.setEmail(email);
        researcher.setPasswordHash(passwordEncoder.encode(TEMPORARY_PASSWORD));
        researcher.setPasswordChangeRequired(true);
        researcher.setName(name);
        researcher.setInitials(buildInitials(name));
        researcher.setRoleDescription("");
        researcher.setBio("");
        researcher.setResearchLines("");
        researcher.setPhotoUrl("");
        researcher.setBannerUrl("");
        researcher.setStatPublications("");
        researcher.setStatProjects("");
        researcher.setStatThesis("");
        researcher.setStatSitePapers("0");
        researcher.setStatJcr("");
        researcherRepository.save(researcher);
    }

    private String storeImageIfPresent(MultipartFile file, String prefix) {
        if (file == null || file.isEmpty()) {
            return "";
        }

        String contentType = file.getContentType() == null ? "" : file.getContentType().toLowerCase(Locale.ROOT);
        if (!contentType.startsWith("image/")) {
            throw new IllegalArgumentException("Solo se permiten archivos de imagen.");
        }

        String originalFilename = file.getOriginalFilename() == null ? "" : file.getOriginalFilename();
        String extension = getExtension(originalFilename);
        if (!ALLOWED_IMAGE_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException("Formato no permitido. Usa JPG, PNG o WEBP.");
        }

        try {
            Path researcherUploadDir = uploadRoot.resolve("researchers");
            Files.createDirectories(researcherUploadDir);
            String filename = prefix + "-" + UUID.randomUUID() + "." + extension;
            Path destination = researcherUploadDir.resolve(filename).normalize();
            Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);
            return "/uploads/researchers/" + filename;
        } catch (IOException exception) {
            throw new IllegalArgumentException("No se pudo guardar la imagen. Intenta nuevamente.");
        }
    }


    private void deleteStoredImage(String imageUrl) {
        String cleanImageUrl = clean(imageUrl);
        if (cleanImageUrl.isBlank() || !cleanImageUrl.startsWith("/uploads/researchers/")) {
            return;
        }

        String filename = cleanImageUrl.substring(cleanImageUrl.lastIndexOf('/') + 1);
        if (filename.isBlank() || filename.contains("..") || filename.contains("/") || filename.contains("\\")) {
            return;
        }

        try {
            Path imagePath = uploadRoot.resolve("researchers").resolve(filename).normalize();
            if (imagePath.startsWith(uploadRoot.resolve("researchers").normalize())) {
                Files.deleteIfExists(imagePath);
            }
        } catch (IOException ignored) {
            // Si el archivo físico no existe o no se puede borrar, al menos quitamos la referencia en base de datos.
        }
    }

    private String getExtension(String filename) {
        int dotIndex = filename.lastIndexOf('.');
        if (dotIndex < 0 || dotIndex == filename.length() - 1) {
            return "";
        }
        return filename.substring(dotIndex + 1).toLowerCase(Locale.ROOT);
    }

    private void normalizePublicationOrder(Long researcherId) {
        List<Publication> publications = publicationRepository.findByResearcherIdOrderBySortOrderAscCreatedAtDesc(researcherId);
        for (int i = 0; i < publications.size(); i++) {
            publications.get(i).setSortOrder(i);
        }
    }

    private void syncSitePapers(Researcher researcher) {
        researcher.setStatSitePapers(String.valueOf(researcher.getPublications().size()));
    }

    private String buildInitials(String name) {
        if (name == null || name.isBlank()) {
            return "SI";
        }
        String cleaned = name.replaceAll("(?i)\\b(Dr|Dra|Mtro|Mtra|Ing|Lic)\\.?\\b", "").trim();
        String[] words = cleaned.split("\\s+");
        StringBuilder initials = new StringBuilder();
        for (int i = 0; i < Math.min(2, words.length); i++) {
            if (!words[i].isBlank()) {
                initials.append(words[i].charAt(0));
            }
        }
        return initials.isEmpty() ? "SI" : initials.toString().toUpperCase();
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private List<String> safeList(List<String> values) {
        return values == null ? new ArrayList<>() : values;
    }
}
