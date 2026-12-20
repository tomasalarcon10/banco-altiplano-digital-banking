package co.altiplano.banca.repository;

import co.altiplano.banca.model.PagoFactura;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PagoFacturaRepository extends JpaRepository<PagoFactura, Long> {
    List<PagoFactura> findByClienteId(Long id);
}
