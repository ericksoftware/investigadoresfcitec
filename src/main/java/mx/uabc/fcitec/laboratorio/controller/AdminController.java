package mx.uabc.fcitec.laboratorio.controller;

import jakarta.servlet.http.HttpSession;
import mx.uabc.fcitec.laboratorio.entity.Researcher;
import mx.uabc.fcitec.laboratorio.service.ResearcherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AdminController {

    private final ResearcherService researcherService;

    public AdminController(ResearcherService researcherService) {
        this.researcherService = researcherService;
    }

    @GetMapping("/admin")
    public String dashboard(HttpSession session, Model model) {
        Long researcherId = getActiveResearcherId(session);
        if (researcherId == null) {
            return "redirect:/login";
        }

        Researcher researcher = researcherService.findResearcherOrThrow(researcherId);
        model.addAttribute("researcher", researcher);
        return "admin";
    }

    @PostMapping("/admin/profile")
    public String updateProfile(@RequestParam String profileName,
                                @RequestParam String profileRole,
                                @RequestParam String profileLines,
                                @RequestParam(name = "profilePhotoFile", required = false) MultipartFile profilePhotoFile,
                                @RequestParam(name = "profileBannerFile", required = false) MultipartFile profileBannerFile,
                                @RequestParam String profileBio,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        Long researcherId = requireActiveResearcherId(session);
        try {
            researcherService.updateProfile(researcherId, profileName, profileRole, profileLines, profilePhotoFile, profileBannerFile, profileBio);
            redirectAttributes.addFlashAttribute("success", "Perfil actualizado correctamente.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/admin";
    }


    @PostMapping("/admin/profile/photo/delete")
    public String deleteProfilePhoto(HttpSession session,
                                     RedirectAttributes redirectAttributes) {
        Long researcherId = requireActiveResearcherId(session);
        researcherService.deleteProfilePhoto(researcherId);
        redirectAttributes.addFlashAttribute("success", "Foto de perfil eliminada correctamente.");
        return "redirect:/admin";
    }

    @PostMapping("/admin/profile/banner/delete")
    public String deleteProfileBanner(HttpSession session,
                                      RedirectAttributes redirectAttributes) {
        Long researcherId = requireActiveResearcherId(session);
        researcherService.deleteProfileBanner(researcherId);
        redirectAttributes.addFlashAttribute("success", "Foto del banner eliminada correctamente.");
        return "redirect:/admin";
    }

    @PostMapping("/admin/stats")
    public String updateStats(@RequestParam String statPublications,
                              @RequestParam String statProjects,
                              @RequestParam String statThesis,
                              @RequestParam String statSitePapers,
                              @RequestParam String statJcr,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        Long researcherId = requireActiveResearcherId(session);
        researcherService.updateStats(researcherId, statPublications, statProjects, statThesis, statSitePapers, statJcr);
        redirectAttributes.addFlashAttribute("success", "Indicadores actualizados correctamente.");
        return "redirect:/admin";
    }

    @PostMapping("/admin/password")
    public String changePassword(@RequestParam String currentPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        Long researcherId = requireActiveResearcherId(session);
        try {
            researcherService.changePassword(researcherId, currentPassword, newPassword, confirmPassword);
            redirectAttributes.addFlashAttribute("success", "Contraseña actualizada correctamente.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/admin";
    }

    @PostMapping("/admin/socials")
    public String updateSocials(@RequestParam(name = "socialName", required = false) List<String> socialNames,
                                @RequestParam(name = "socialUrl", required = false) List<String> socialUrls,
                                @RequestParam(name = "customSocialName", required = false) String customSocialName,
                                @RequestParam(name = "customSocialUrl", required = false) String customSocialUrl,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        Long researcherId = requireActiveResearcherId(session);
        List<String> names = new ArrayList<>(socialNames == null ? List.of() : socialNames);
        List<String> urls = new ArrayList<>(socialUrls == null ? List.of() : socialUrls);

        if (customSocialName != null && !customSocialName.isBlank()) {
            names.add(customSocialName);
            urls.add(customSocialUrl == null ? "" : customSocialUrl);
        }

        researcherService.replaceSocialLinks(researcherId, names, urls);
        redirectAttributes.addFlashAttribute("success", "Links actualizados correctamente.");
        return "redirect:/admin";
    }

    @PostMapping("/admin/publications")
    public String savePublication(@RequestParam(required = false) Long paperId,
                                  @RequestParam String paperTitle,
                                  @RequestParam String paperLink,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {
        Long researcherId = requireActiveResearcherId(session);
        researcherService.savePublication(researcherId, paperId, paperTitle, paperLink);
        redirectAttributes.addFlashAttribute("success", "Publicación guardada correctamente.");
        return "redirect:/admin";
    }

    @PostMapping("/admin/publications/{id}/delete")
    public String deletePublication(@PathVariable Long id,
                                    HttpSession session,
                                    RedirectAttributes redirectAttributes) {
        Long researcherId = requireActiveResearcherId(session);
        researcherService.deletePublication(researcherId, id);
        redirectAttributes.addFlashAttribute("success", "Publicación eliminada correctamente.");
        return "redirect:/admin";
    }

    @PostMapping("/admin/publications/{id}/move")
    public String movePublication(@PathVariable Long id,
                                  @RequestParam int direction,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {
        Long researcherId = requireActiveResearcherId(session);
        researcherService.movePublication(researcherId, id, direction);
        redirectAttributes.addFlashAttribute("success", "Orden actualizado correctamente.");
        return "redirect:/admin";
    }

    private Long getActiveResearcherId(HttpSession session) {
        Object value = session.getAttribute(PublicController.ACTIVE_RESEARCHER_ID);
        return value instanceof Long id ? id : null;
    }

    private Long requireActiveResearcherId(HttpSession session) {
        Long researcherId = getActiveResearcherId(session);
        if (researcherId == null) {
            throw new IllegalStateException("Sesión expirada.");
        }
        return researcherId;
    }
}
