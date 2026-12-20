package co.altiplano.banca.service;

import co.altiplano.banca.model.RegistroAuditoria;
import co.altiplano.banca.repository.RegistroAuditoriaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/** Writes one audit record per create, update or delete (same transaction as the change). */
@Service
public class AuditService {
    private final RegistroAuditoriaRepository repo;

    public AuditService(RegistroAuditoriaRepository repo) {
        this.repo = repo;
    }

    public void log(String accion, String entidad, Long id) {
        repo.save(new RegistroAuditoria(accion, entidad, id));
    }

    public List<RegistroAuditoria> ultimos() {
        return repo.findTop100ByOrderByIdDesc();
    }
}
