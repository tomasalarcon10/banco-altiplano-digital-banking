package co.altiplano.banca.repository;

import co.altiplano.banca.model.MovimientoFondo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovimientoFondoRepository extends JpaRepository<MovimientoFondo, Long> {
    List<MovimientoFondo> findByParticipacionFondoId(Long id);
}
