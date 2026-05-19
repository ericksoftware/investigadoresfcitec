package mx.uabc.fcitec.laboratorio.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Entity
@Table(name = "researchers")
public class Researcher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Column(name = "password_change_required", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 1")
    private boolean passwordChangeRequired = true;

    @Column(nullable = false, length = 160)
    private String name;

    @Column(nullable = false, length = 12)
    private String initials;

    @Column(name = "role_description", length = 180)
    private String roleDescription;

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(name = "photo_url", length = 500)
    private String photoUrl;

    @Column(name = "banner_url", length = 500)
    private String bannerUrl;

    @Column(name = "research_lines", length = 500)
    private String researchLines;

    @Column(name = "stat_publications", length = 40)
    private String statPublications;

    @Column(name = "stat_projects", length = 40)
    private String statProjects;

    @Column(name = "stat_thesis", length = 40)
    private String statThesis;

    @Column(name = "stat_site_papers", length = 40)
    private String statSitePapers;

    @Column(name = "stat_jcr", length = 40)
    private String statJcr;

    @OneToMany(mappedBy = "researcher", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC, createdAt DESC")
    private List<Publication> publications = new ArrayList<>();

    @OneToMany(mappedBy = "researcher", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC, name ASC")
    private List<SocialLink> socialLinks = new ArrayList<>();

    public List<String> getResearchLineList() {
        if (researchLines == null || researchLines.isBlank()) {
            return List.of();
        }
        return Arrays.stream(researchLines.split(","))
                .map(String::trim)
                .filter(value -> !value.isBlank())
                .toList();
    }

    public boolean hasPhoto() {
        return photoUrl != null && !photoUrl.isBlank();
    }

    public boolean hasBanner() {
        return bannerUrl != null && !bannerUrl.isBlank();
    }

    public boolean hasAnyStats() {
        return isNotBlank(statPublications)
                || isNotBlank(statProjects)
                || isNotBlank(statThesis)
                || isNotBlank(statSitePapers)
                || isNotBlank(statJcr);
    }

    public void addPublication(Publication publication) {
        publications.add(publication);
        publication.setResearcher(this);
    }

    public void addSocialLink(SocialLink socialLink) {
        socialLinks.add(socialLink);
        socialLink.setResearcher(this);
    }

    private boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public boolean isPasswordChangeRequired() { return passwordChangeRequired; }
    public void setPasswordChangeRequired(boolean passwordChangeRequired) { this.passwordChangeRequired = passwordChangeRequired; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getInitials() { return initials; }
    public void setInitials(String initials) { this.initials = initials; }

    public String getRoleDescription() { return roleDescription; }
    public void setRoleDescription(String roleDescription) { this.roleDescription = roleDescription; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public String getBannerUrl() { return bannerUrl; }
    public void setBannerUrl(String bannerUrl) { this.bannerUrl = bannerUrl; }

    public String getResearchLines() { return researchLines; }
    public void setResearchLines(String researchLines) { this.researchLines = researchLines; }

    public String getStatPublications() { return statPublications; }
    public void setStatPublications(String statPublications) { this.statPublications = statPublications; }

    public String getStatProjects() { return statProjects; }
    public void setStatProjects(String statProjects) { this.statProjects = statProjects; }

    public String getStatThesis() { return statThesis; }
    public void setStatThesis(String statThesis) { this.statThesis = statThesis; }

    public String getStatSitePapers() { return statSitePapers; }
    public void setStatSitePapers(String statSitePapers) { this.statSitePapers = statSitePapers; }

    public String getStatJcr() { return statJcr; }
    public void setStatJcr(String statJcr) { this.statJcr = statJcr; }

    public List<Publication> getPublications() { return publications; }
    public void setPublications(List<Publication> publications) { this.publications = publications; }

    public List<SocialLink> getSocialLinks() { return socialLinks; }
    public void setSocialLinks(List<SocialLink> socialLinks) { this.socialLinks = socialLinks; }
}
