package mx.uabc.fcitec.laboratorio.controller;

import jakarta.servlet.http.HttpSession;
import mx.uabc.fcitec.laboratorio.entity.Publication;
import mx.uabc.fcitec.laboratorio.entity.Researcher;
import mx.uabc.fcitec.laboratorio.service.ResearcherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class PublicController {

    public static final String ACTIVE_RESEARCHER_ID = "ACTIVE_RESEARCHER_ID";

    private final ResearcherService researcherService;

    public PublicController(ResearcherService researcherService) {
        this.researcherService = researcherService;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Researcher> researchers = researcherService.findAllResearchers();
        List<Publication> recentPublications = researcherService.findRecentPublications();

        int totalPapers = researchers.stream().mapToInt(researcher -> researcher.getPublications().size()).sum();
        int totalProjects = researchers.stream()
                .map(Researcher::getStatProjects)
                .mapToInt(this::parseFirstNumber)
                .sum();

        model.addAttribute("researchers", researchers);
        model.addAttribute("recentPublications", recentPublications);
        model.addAttribute("totalResearchers", researchers.size());
        model.addAttribute("totalPapers", totalPapers);
        model.addAttribute("totalProjects", totalProjects);
        return "home";
    }

    @GetMapping("/perfil/{id}")
    public String profile(@PathVariable Long id, Model model) {
        model.addAttribute("researcher", researcherService.findResearcherOrThrow(id));
        return "profile";
    }

    @GetMapping("/login")
    public String login(HttpSession session) {
        if (session.getAttribute(ACTIVE_RESEARCHER_ID) != null) {
            return "redirect:/admin";
        }
        return "login";
    }

    @PostMapping("/login")
    public String authenticate(@RequestParam String email,
                               @RequestParam String password,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        return researcherService.authenticate(email, password)
                .map(researcher -> {
                    session.setAttribute(ACTIVE_RESEARCHER_ID, researcher.getId());
                    return "redirect:/admin";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("loginError", "Credenciales incorrectas.");
                    return "redirect:/login";
                });
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    private int parseFirstNumber(String value) {
        if (value == null) {
            return 0;
        }
        String onlyNumbers = value.replaceAll("[^0-9]", "");
        if (onlyNumbers.isBlank()) {
            return 0;
        }
        return Integer.parseInt(onlyNumbers);
    }
}
