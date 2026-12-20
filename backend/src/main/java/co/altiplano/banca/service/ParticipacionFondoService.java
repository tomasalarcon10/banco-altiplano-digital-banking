package co.altiplano.banca.service;

import co.altiplano.banca.dto.ParticipacionFondoDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.ParticipacionFondo;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ParticipacionFondoService {
    private final ParticipacionFondoRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ParticipacionFondoService(ParticipacionFondoRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ParticipacionFondoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ParticipacionFondoDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ParticipacionFondoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcParticipacionFondo(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        ParticipacionFondo e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Fondo", e.getFondo());
        m.put("Perfil de riesgo", e.getPerfilRiesgo());
        m.put("Valor de la unidad hoy", e.getValorUnidad());
        m.put("Valor de la unidad hace 30 días", e.getValorUnidad30());
        m.put("Valor de la unidad hace 365 días", e.getValorUnidad365());
        m.put("Unidades", e.getUnidades());
        m.put("Advertencia de riesgo aceptada", e.getAdvertenciaAceptada());
        m.putAll(rules.calcParticipacionFondo(e));
        return m;
    }

    @Transactional
    public ParticipacionFondoDTO create(ParticipacionFondoDTO dto) {
        ParticipacionFondo e = new ParticipacionFondo();
        apply(dto, e);
        rules.onParticipacionFondo(e, true);
        e = repo.save(e);
        audit.log("CREAR", "ParticipacionFondo", e.getId());
        return toDto(e);
    }

    @Transactional
    public ParticipacionFondoDTO update(Long id, ParticipacionFondoDTO dto) {
        ParticipacionFondo e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onParticipacionFondo(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "ParticipacionFondo", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "ParticipacionFondo", id);
    }

    private ParticipacionFondo get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("ParticipacionFondo", id));
    }

    private void apply(ParticipacionFondoDTO dto, ParticipacionFondo e) {
        e.setFondo(dto.getFondo());
        Opciones.validar("Perfil de riesgo", dto.getPerfilRiesgo(), "conservador", "moderado", "agresivo");
        e.setPerfilRiesgo(dto.getPerfilRiesgo());
        e.setImagen(dto.getImagen());
        e.setValorUnidad(dto.getValorUnidad());
        e.setValorUnidad30(dto.getValorUnidad30());
        e.setValorUnidad365(dto.getValorUnidad365());
        e.setUnidades(dto.getUnidades());
        e.setAdvertenciaAceptada(dto.getAdvertenciaAceptada());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private ParticipacionFondoDTO toDto(ParticipacionFondo e) {
        ParticipacionFondoDTO d = mapper.map(e, ParticipacionFondoDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
