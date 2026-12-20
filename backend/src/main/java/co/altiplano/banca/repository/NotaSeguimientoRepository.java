package co.altiplano.banca.repository;

import co.altiplano.banca.model.NotaSeguimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotaSeguimientoRepository extends JpaRepository<NotaSeguimiento, Long> {
    List<NotaSeguimiento> findBySolicitudId(Long id);
}
