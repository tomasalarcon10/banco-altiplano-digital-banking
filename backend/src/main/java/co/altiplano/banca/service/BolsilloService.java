package co.altiplano.banca.service;

import co.altiplano.banca.dto.BolsilloDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Bolsillo;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BolsilloService {
    private final BolsilloRepository repo;
    private final CuentaRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public BolsilloService(BolsilloRepository repo, CuentaRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<BolsilloDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<BolsilloDTO> findByParent(Long parentId) {
        return repo.findByCuentaId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public BolsilloDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcBolsillo(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Bolsillo e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Nombre", e.getNombre());
        m.put("Meta de ahorro", e.getMeta());
        m.put("Fecha meta", e.getFechaMeta());
        m.put("Saldo", e.getSaldo());
        m.putAll(rules.calcBolsillo(e));
        return m;
    }

    @Transactional
    public BolsilloDTO create(BolsilloDTO dto) {
        Bolsillo e = new Bolsillo();
        apply(dto, e);
        rules.onBolsillo(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Bolsillo", e.getId());
        return toDto(e);
    }

    @Transactional
    public BolsilloDTO update(Long id, BolsilloDTO dto) {
        Bolsillo e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onBolsillo(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Bolsillo", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Bolsillo", id);
    }

    private Bolsillo get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Bolsillo", id));
    }

    private void apply(BolsilloDTO dto, Bolsillo e) {
        e.setNombre(dto.getNombre());
        e.setIcono(dto.getIcono());
        e.setMeta(dto.getMeta());
        e.setFechaMeta(dto.getFechaMeta());
        e.setSaldo(dto.getSaldo());
        if (dto.getCuentaId() == null) throw new BusinessException("REQ", "Cuenta");
        e.setCuenta(parentRepo.findById(dto.getCuentaId()).orElseThrow(() -> new NotFoundException("Cuenta", dto.getCuentaId())));
    }

    private BolsilloDTO toDto(Bolsillo e) {
        BolsilloDTO d = mapper.map(e, BolsilloDTO.class);
        if (e.getCuenta() != null) d.setCuentaId(e.getCuenta().getId());
        return d;
    }
}
