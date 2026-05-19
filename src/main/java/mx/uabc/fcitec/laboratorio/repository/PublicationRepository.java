package mx.uabc.fcitec.laboratorio.repository;

import mx.uabc.fcitec.laboratorio.entity.Publication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PublicationRepository extends JpaRepository<Publication, Long> {
    List<Publication> findTop8ByOrderByCreatedAtDesc();
    List<Publication> findByResearcherIdOrderBySortOrderAscCreatedAtDesc(Long researcherId);
    Optional<Publication> findByIdAndResearcherId(Long id, Long researcherId);
}
