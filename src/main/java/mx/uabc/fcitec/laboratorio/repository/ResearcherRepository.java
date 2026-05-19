package mx.uabc.fcitec.laboratorio.repository;

import mx.uabc.fcitec.laboratorio.entity.Researcher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ResearcherRepository extends JpaRepository<Researcher, Long> {
    Optional<Researcher> findByEmailIgnoreCase(String email);
    List<Researcher> findAllByOrderByIdAsc();
}
