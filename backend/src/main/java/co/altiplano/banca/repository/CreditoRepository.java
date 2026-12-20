package co.altiplano.banca.repository;

import co.altiplano.banca.model.Credito;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CreditoRepository extends JpaRepository<Credito, Long> {
    List<Credito> findByClienteId(Long id);
}
