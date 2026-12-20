package co.altiplano.banca.repository;

import co.altiplano.banca.model.Bolsillo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BolsilloRepository extends JpaRepository<Bolsillo, Long> {
    List<Bolsillo> findByCuentaId(Long id);
}
