package co.altiplano.banca.repository;

import co.altiplano.banca.model.Destinatario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DestinatarioRepository extends JpaRepository<Destinatario, Long> {
    List<Destinatario> findByClienteId(Long id);
}
