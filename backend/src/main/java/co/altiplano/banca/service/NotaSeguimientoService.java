package co.altiplano.banca.service;

import co.altiplano.banca.dto.NotaSeguimientoDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.NotaSeguimiento;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class NotaSeguimientoService {
    private final NotaSeguimientoRepository repo;
    private final SolicitudRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public NotaSeguimientoService(NotaSeguimientoRepository repo, SolicitudRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<NotaSeguimientoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<NotaSeguimientoDTO> findByParent(Long parentId) {
        return repo.findBySolicitudId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public NotaSeguimientoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcNotaSeguimiento(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        NotaSeguimiento e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Fecha", e.getFecha());
        m.put("Autor", e.getAutor());
        m.put("Nota", e.getNota());
        m.putAll(rules.calcNotaSeguimiento(e));
        return m;
    }

    @Transactional
    public NotaSeguimientoDTO create(NotaSeguimientoDTO dto) {
        NotaSeguimiento e = new NotaSeguimiento();
        apply(dto, e);
        rules.onNotaSeguimiento(e, true);
        e = repo.save(e);
        audit.log("CREAR", "NotaSeguimiento", e.getId());
        return toDto(e);
    }

    @Transactional
    public NotaSeguimientoDTO update(Long id, NotaSeguimientoDTO dto) {
        NotaSeguimiento e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onNotaSeguimiento(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "NotaSeguimiento", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "NotaSeguimiento", id);
    }

    private NotaSeguimiento get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("NotaSeguimiento", id));
    }

    private void apply(NotaSeguimientoDTO dto, NotaSeguimiento e) {
        e.setFecha(dto.getFecha());
        e.setAutor(dto.getAutor());
        e.setNota(dto.getNota());
        if (dto.getSolicitudId() == null) throw new BusinessException("REQ", "Solicitud");
        e.setSolicitud(parentRepo.findById(dto.getSolicitudId()).orElseThrow(() -> new NotFoundException("Solicitud", dto.getSolicitudId())));
    }

    private NotaSeguimientoDTO toDto(NotaSeguimiento e) {
        NotaSeguimientoDTO d = mapper.map(e, NotaSeguimientoDTO.class);
        if (e.getSolicitud() != null) d.setSolicitudId(e.getSolicitud().getId());
        return d;
    }
}
