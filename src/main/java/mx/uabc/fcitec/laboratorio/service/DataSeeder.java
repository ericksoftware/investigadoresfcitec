package mx.uabc.fcitec.laboratorio.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ResearcherService researcherService;
    private final boolean seedEnabled;

    public DataSeeder(ResearcherService researcherService, @Value("${app.seed.enabled:true}") boolean seedEnabled) {
        this.researcherService = researcherService;
        this.seedEnabled = seedEnabled;
    }

    @Override
    public void run(String... args) {
        if (seedEnabled) {
            researcherService.ensureInitialResearchers();
        }
    }
}
