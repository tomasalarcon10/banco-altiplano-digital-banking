package co.altiplano.banca.repository;

import co.altiplano.banca.model.Comprobante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComprobanteRepository extends JpaRepository<Comprobante, Long> {
    List<Comprobante> findByTransferenciaId(Long id);
}
