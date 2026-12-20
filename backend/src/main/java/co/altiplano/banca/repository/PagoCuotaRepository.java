package co.altiplano.banca.repository;

import co.altiplano.banca.model.PagoCuota;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PagoCuotaRepository extends JpaRepository<PagoCuota, Long> {
    List<PagoCuota> findByCuotaCreditoId(Long id);
}
