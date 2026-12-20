package co.altiplano.banca.service;

import co.altiplano.banca.dto.LlaveBreBDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.LlaveBreB;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class LlaveBreBService {
    private final LlaveBreBRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public LlaveBreBService(LlaveBreBRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<LlaveBreBDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<LlaveBreBDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public LlaveBreBDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcLlaveBreB(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        LlaveBreB e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Tipo", e.getTipo());
        m.put("Valor de la llave", e.getValor());
        m.put("Cuenta asociada", e.getCuentaAsociada());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcLlaveBreB(e));
        return m;
    }

    @Transactional
    public LlaveBreBDTO create(LlaveBreBDTO dto) {
        LlaveBreB e = new LlaveBreB();
        apply(dto, e);
        rules.onLlaveBreB(e, true);
        e = repo.save(e);
        audit.log("CREAR", "LlaveBreB", e.getId());
        return toDto(e);
    }

    @Transactional
    public LlaveBreBDTO update(Long id, LlaveBreBDTO dto) {
        LlaveBreB e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onLlaveBreB(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "LlaveBreB", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "LlaveBreB", id);
    }

    private LlaveBreB get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("LlaveBreB", id));
    }

    private void apply(LlaveBreBDTO dto, LlaveBreB e) {
        Opciones.validar("Tipo", dto.getTipo(), "c\u00e9dula", "celular", "correo", "alfanum\u00e9rica");
        e.setTipo(dto.getTipo());
        e.setValor(dto.getValor());
        e.setCuentaAsociada(dto.getCuentaAsociada());
        Opciones.validar("Estado", dto.getEstado(), "activa", "inactiva");
        e.setEstado(dto.getEstado());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private LlaveBreBDTO toDto(LlaveBreB e) {
        LlaveBreBDTO d = mapper.map(e, LlaveBreBDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
