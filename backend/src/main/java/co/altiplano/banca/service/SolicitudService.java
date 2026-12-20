package co.altiplano.banca.service;

import co.altiplano.banca.dto.SolicitudDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Solicitud;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class SolicitudService {
    private final SolicitudRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public SolicitudService(SolicitudRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<SolicitudDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<SolicitudDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public SolicitudDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcSolicitud(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Solicitud e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Tipo", e.getTipo());
        m.put("Descripción", e.getDescripcion());
        m.put("Fecha", e.getFecha());
        m.put("Asesor asignado", e.getAsesor());
        m.put("Estado", e.getEstado());
        m.put("Respuesta al cliente", e.getRespuesta());
        m.put("Fecha de cierre", e.getFechaCierre());
        m.putAll(rules.calcSolicitud(e));
        return m;
    }

    @Transactional
    public SolicitudDTO create(SolicitudDTO dto) {
        Solicitud e = new Solicitud();
        apply(dto, e);
        rules.onSolicitud(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Solicitud", e.getId());
        return toDto(e);
    }

    @Transactional
    public SolicitudDTO update(Long id, SolicitudDTO dto) {
        Solicitud e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onSolicitud(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Solicitud", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Solicitud", id);
    }

    private Solicitud get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Solicitud", id));
    }

    private void apply(SolicitudDTO dto, Solicitud e) {
        Opciones.validar("Tipo", dto.getTipo(), "reclamo", "bloqueo", "desbloqueo", "aumento de cupo", "retiro sin tarjeta");
        e.setTipo(dto.getTipo());
        e.setDescripcion(dto.getDescripcion());
        e.setFecha(dto.getFecha());
        e.setAsesor(dto.getAsesor());
        Opciones.validar("Estado", dto.getEstado(), "abierta", "en gesti\u00f3n", "escalada", "cerrada");
        e.setEstado(dto.getEstado());
        e.setRespuesta(dto.getRespuesta());
        e.setFechaCierre(dto.getFechaCierre());
        e.setAdjunto(dto.getAdjunto());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private SolicitudDTO toDto(Solicitud e) {
        SolicitudDTO d = mapper.map(e, SolicitudDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
