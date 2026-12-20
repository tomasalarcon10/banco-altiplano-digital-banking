package co.altiplano.banca.service;

import co.altiplano.banca.dto.DispositivoDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Dispositivo;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DispositivoService {
    private final DispositivoRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public DispositivoService(DispositivoRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<DispositivoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<DispositivoDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public DispositivoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcDispositivo(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Dispositivo e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Nombre del equipo", e.getNombreEquipo());
        m.put("Sistema operativo", e.getSistemaOperativo());
        m.put("Fecha de inscripción", e.getFechaInscripcion());
        m.put("Última conexión", e.getUltimaConexion());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcDispositivo(e));
        return m;
    }

    @Transactional
    public DispositivoDTO create(DispositivoDTO dto) {
        Dispositivo e = new Dispositivo();
        apply(dto, e);
        rules.onDispositivo(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Dispositivo", e.getId());
        return toDto(e);
    }

    @Transactional
    public DispositivoDTO update(Long id, DispositivoDTO dto) {
        Dispositivo e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onDispositivo(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Dispositivo", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Dispositivo", id);
    }

    private Dispositivo get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Dispositivo", id));
    }

    private void apply(DispositivoDTO dto, Dispositivo e) {
        e.setNombreEquipo(dto.getNombreEquipo());
        Opciones.validar("Sistema operativo", dto.getSistemaOperativo(), "Android", "iOS", "Windows", "macOS");
        e.setSistemaOperativo(dto.getSistemaOperativo());
        e.setFechaInscripcion(dto.getFechaInscripcion());
        e.setUltimaConexion(dto.getUltimaConexion());
        Opciones.validar("Estado", dto.getEstado(), "confiable", "revocado");
        e.setEstado(dto.getEstado());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private DispositivoDTO toDto(Dispositivo e) {
        DispositivoDTO d = mapper.map(e, DispositivoDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
