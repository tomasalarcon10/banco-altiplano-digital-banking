package co.altiplano.banca.repository;

import co.altiplano.banca.model.Dispositivo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DispositivoRepository extends JpaRepository<Dispositivo, Long> {
    List<Dispositivo> findByClienteId(Long id);
}
