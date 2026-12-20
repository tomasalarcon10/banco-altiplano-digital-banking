package co.altiplano.banca.repository;

import co.altiplano.banca.model.CuotaCredito;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CuotaCreditoRepository extends JpaRepository<CuotaCredito, Long> {
    List<CuotaCredito> findByCreditoId(Long id);
}
