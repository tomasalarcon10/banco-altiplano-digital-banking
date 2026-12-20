package co.altiplano.banca.repository;

import co.altiplano.banca.model.Tarjeta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TarjetaRepository extends JpaRepository<Tarjeta, Long> {
    List<Tarjeta> findByClienteId(Long id);
}
