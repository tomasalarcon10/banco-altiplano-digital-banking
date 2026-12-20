package co.altiplano.banca.repository;

import co.altiplano.banca.model.CuotaCompra;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CuotaCompraRepository extends JpaRepository<CuotaCompra, Long> {
    List<CuotaCompra> findByCompraId(Long id);
}
