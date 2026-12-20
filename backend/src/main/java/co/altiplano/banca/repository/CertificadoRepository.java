package co.altiplano.banca.repository;

import co.altiplano.banca.model.Certificado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CertificadoRepository extends JpaRepository<Certificado, Long> {
    List<Certificado> findByClienteId(Long id);
}
