package co.altiplano.banca.service;

import co.altiplano.banca.dto.RecargaDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Recarga;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class RecargaService {
    private final RecargaRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public RecargaService(RecargaRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<RecargaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<RecargaDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public RecargaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcRecarga(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Recarga e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Operador", e.getOperador());
        m.put("Celular", e.getCelular());
        m.put("Valor", e.getValor());
        m.put("Fecha", e.getFecha());
        m.putAll(rules.calcRecarga(e));
        return m;
    }

    @Transactional
    public RecargaDTO create(RecargaDTO dto) {
        Recarga e = new Recarga();
        apply(dto, e);
        rules.onRecarga(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Recarga", e.getId());
        return toDto(e);
    }

    @Transactional
    public RecargaDTO update(Long id, RecargaDTO dto) {
        Recarga e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onRecarga(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Recarga", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Recarga", id);
    }

    private Recarga get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Recarga", id));
    }

    private void apply(RecargaDTO dto, Recarga e) {
        Opciones.validar("Operador", dto.getOperador(), "Claro", "Movistar", "Tigo", "WOM");
        e.setOperador(dto.getOperador());
        e.setCelular(dto.getCelular());
        e.setValor(dto.getValor());
        e.setFecha(dto.getFecha());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private RecargaDTO toDto(Recarga e) {
        RecargaDTO d = mapper.map(e, RecargaDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
