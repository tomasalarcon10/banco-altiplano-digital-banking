package co.altiplano.banca.repository;

import co.altiplano.banca.model.Cdt;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CdtRepository extends JpaRepository<Cdt, Long> {
    List<Cdt> findByClienteId(Long id);
}
