package mx.uabc.fcitec.laboratorio.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.text.Normalizer;
import java.util.Locale;

@Entity
@Table(name = "social_links")
public class SocialLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String name;

    @Column(nullable = false, length = 700)
    private String url;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "researcher_id", nullable = false)
    private Researcher researcher;

    public boolean isEmail() {
        String normalized = normalizeName(name);
        return normalized.equals("correo") || normalized.equals("email") || normalized.equals("mail");
    }

    public String getHref() {
        if (url == null || url.isBlank()) {
            return "#";
        }
        String trimmed = url.trim();
        if (isEmail()) {
            return trimmed.startsWith("mailto:") ? trimmed : "mailto:" + trimmed;
        }
        if (trimmed.startsWith("http://") || trimmed.startsWith("https://") || trimmed.startsWith("mailto:")) {
            return trimmed;
        }
        return "https://" + trimmed.replaceFirst("^/+", "");
    }

    public String getShortLabel() {
        if (name == null || name.isBlank()) {
            return "--";
        }
        String[] words = name.trim().split("\\s+");
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < Math.min(2, words.length); i++) {
            builder.append(words[i].charAt(0));
        }
        return builder.toString().toUpperCase();
    }

    public boolean isIconAvailable() {
        return getIconSlug() != null;
    }

    public String getIconUrl() {
        String slug = getIconSlug();
        if (slug == null) {
            return null;
        }
        return "https://cdn.simpleicons.org/" + slug + "/183B73";
    }

    public String getIconSlug() {
        String normalized = normalizeName(name);

        if (normalized.contains("orcid")) return "orcid";
        if (normalized.contains("google scholar") || normalized.equals("scholar") || normalized.contains("google academico")) return "googlescholar";
        if (normalized.contains("researchgate") || normalized.contains("research gate")) return "researchgate";
        if (normalized.contains("linkedin")) return "linkedin";
        if (normalized.contains("github")) return "github";
        if (normalized.contains("scopus")) return "scopus";
        if (normalized.contains("semantic scholar")) return "semanticscholar";
        if (normalized.contains("academia")) return "academia";
        if (normalized.contains("dblp")) return "dblp";
        if (normalized.contains("youtube")) return "youtube";
        if (normalized.equals("x") || normalized.contains("twitter")) return "x";
        if (normalized.contains("facebook")) return "facebook";
        if (normalized.contains("instagram")) return "instagram";
        if (normalized.contains("tiktok")) return "tiktok";
        if (normalized.contains("medium")) return "medium";
        if (normalized.contains("wordpress")) return "wordpress";
        if (normalized.contains("gitlab")) return "gitlab";
        if (normalized.contains("bitbucket")) return "bitbucket";
        if (normalized.contains("mendeley")) return "mendeley";
        if (normalized.contains("figshare")) return "figshare";
        if (normalized.contains("zenodo")) return "zenodo";

        return null;
    }

    private String normalizeName(String value) {
        if (value == null) {
            return "";
        }

        String normalized = Normalizer.normalize(value, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .trim();

        return normalized
                .replaceAll("[._-]+", " ")
                .replaceAll("\\s+", " ");
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }

    public Researcher getResearcher() { return researcher; }
    public void setResearcher(Researcher researcher) { this.researcher = researcher; }
}
