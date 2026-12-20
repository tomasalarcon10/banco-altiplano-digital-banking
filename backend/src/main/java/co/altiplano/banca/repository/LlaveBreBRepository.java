package co.altiplano.banca.repository;

import co.altiplano.banca.model.LlaveBreB;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LlaveBreBRepository extends JpaRepository<LlaveBreB, Long> {
    List<LlaveBreB> findByClienteId(Long id);
}
