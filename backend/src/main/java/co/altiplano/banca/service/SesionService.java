package co.altiplano.banca.service;

import co.altiplano.banca.dto.SesionDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Sesion;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class SesionService {
    private final SesionRepository repo;
    private final DispositivoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public SesionService(SesionRepository repo, DispositivoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<SesionDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<SesionDTO> findByParent(Long parentId) {
        return repo.findByDispositivoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public SesionDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcSesion(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Sesion e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Inicio", e.getInicio());
        m.put("Fin", e.getFin());
        m.put("IP", e.getIp());
        m.put("Ciudad aproximada", e.getCiudad());
        m.put("Resultado", e.getResultado());
        m.putAll(rules.calcSesion(e));
        return m;
    }

    @Transactional
    public SesionDTO create(SesionDTO dto) {
        Sesion e = new Sesion();
        apply(dto, e);
        rules.onSesion(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Sesion", e.getId());
        return toDto(e);
    }

    @Transactional
    public SesionDTO update(Long id, SesionDTO dto) {
        Sesion e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onSesion(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Sesion", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Sesion", id);
    }

    private Sesion get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Sesion", id));
    }

    private void apply(SesionDTO dto, Sesion e) {
        e.setInicio(dto.getInicio());
        e.setFin(dto.getFin());
        e.setIp(dto.getIp());
        e.setCiudad(dto.getCiudad());
        Opciones.validar("Resultado", dto.getResultado(), "exitosa", "clave errada", "bloqueada");
        e.setResultado(dto.getResultado());
        if (dto.getDispositivoId() == null) throw new BusinessException("REQ", "Dispositivo");
        e.setDispositivo(parentRepo.findById(dto.getDispositivoId()).orElseThrow(() -> new NotFoundException("Dispositivo", dto.getDispositivoId())));
    }

    private SesionDTO toDto(Sesion e) {
        SesionDTO d = mapper.map(e, SesionDTO.class);
        if (e.getDispositivo() != null) d.setDispositivoId(e.getDispositivo().getId());
        return d;
    }
}
