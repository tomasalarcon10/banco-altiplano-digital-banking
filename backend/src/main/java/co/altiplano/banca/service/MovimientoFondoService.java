package co.altiplano.banca.service;

import co.altiplano.banca.dto.MovimientoFondoDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.MovimientoFondo;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class MovimientoFondoService {
    private final MovimientoFondoRepository repo;
    private final ParticipacionFondoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public MovimientoFondoService(MovimientoFondoRepository repo, ParticipacionFondoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<MovimientoFondoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<MovimientoFondoDTO> findByParent(Long parentId) {
        return repo.findByParticipacionFondoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public MovimientoFondoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcMovimientoFondo(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        MovimientoFondo e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Tipo", e.getTipo());
        m.put("Fecha", e.getFecha());
        m.put("Valor", e.getValor());
        m.putAll(rules.calcMovimientoFondo(e));
        return m;
    }

    @Transactional
    public MovimientoFondoDTO create(MovimientoFondoDTO dto) {
        MovimientoFondo e = new MovimientoFondo();
        apply(dto, e);
        rules.onMovimientoFondo(e, true);
        e = repo.save(e);
        audit.log("CREAR", "MovimientoFondo", e.getId());
        return toDto(e);
    }

    @Transactional
    public MovimientoFondoDTO update(Long id, MovimientoFondoDTO dto) {
        MovimientoFondo e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onMovimientoFondo(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "MovimientoFondo", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "MovimientoFondo", id);
    }

    private MovimientoFondo get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("MovimientoFondo", id));
    }

    private void apply(MovimientoFondoDTO dto, MovimientoFondo e) {
        Opciones.validar("Tipo", dto.getTipo(), "aporte", "retiro");
        e.setTipo(dto.getTipo());
        e.setFecha(dto.getFecha());
        e.setValor(dto.getValor());
        if (dto.getParticipacionFondoId() == null) throw new BusinessException("REQ", "ParticipacionFondo");
        e.setParticipacionFondo(parentRepo.findById(dto.getParticipacionFondoId()).orElseThrow(() -> new NotFoundException("ParticipacionFondo", dto.getParticipacionFondoId())));
    }

    private MovimientoFondoDTO toDto(MovimientoFondo e) {
        MovimientoFondoDTO d = mapper.map(e, MovimientoFondoDTO.class);
        if (e.getParticipacionFondo() != null) d.setParticipacionFondoId(e.getParticipacionFondo().getId());
        return d;
    }
}
