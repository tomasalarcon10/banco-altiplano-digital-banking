package co.altiplano.banca.repository;

import co.altiplano.banca.model.Transferencia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransferenciaRepository extends JpaRepository<Transferencia, Long> {
    List<Transferencia> findByClienteId(Long id);
}
