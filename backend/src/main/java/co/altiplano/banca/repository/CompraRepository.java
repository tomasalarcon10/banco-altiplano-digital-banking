package co.altiplano.banca.repository;

import co.altiplano.banca.model.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CompraRepository extends JpaRepository<Compra, Long> {
    List<Compra> findByTarjetaId(Long id);
}
