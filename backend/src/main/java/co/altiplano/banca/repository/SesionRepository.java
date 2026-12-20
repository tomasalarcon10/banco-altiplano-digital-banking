package co.altiplano.banca.repository;

import co.altiplano.banca.model.Sesion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SesionRepository extends JpaRepository<Sesion, Long> {
    List<Sesion> findByDispositivoId(Long id);
}
