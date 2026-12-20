package co.altiplano.banca.repository;

import co.altiplano.banca.model.Recarga;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecargaRepository extends JpaRepository<Recarga, Long> {
    List<Recarga> findByClienteId(Long id);
}
