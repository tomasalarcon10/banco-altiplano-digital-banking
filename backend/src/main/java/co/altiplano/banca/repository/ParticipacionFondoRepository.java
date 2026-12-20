package co.altiplano.banca.repository;

import co.altiplano.banca.model.ParticipacionFondo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ParticipacionFondoRepository extends JpaRepository<ParticipacionFondo, Long> {
    List<ParticipacionFondo> findByClienteId(Long id);
}
