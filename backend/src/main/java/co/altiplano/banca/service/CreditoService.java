package co.altiplano.banca.service;

import co.altiplano.banca.dto.CreditoDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Credito;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CreditoService {
    private final CreditoRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CreditoService(CreditoRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CreditoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CreditoDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CreditoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCredito(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Credito e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Tipo", e.getTipo());
        m.put("Monto desembolsado", e.getMonto());
        m.put("Plazo (meses)", e.getPlazoMeses());
        m.put("Tasa efectiva anual", e.getTasaEa());
        m.put("Fecha de desembolso", e.getFechaDesembolso());
        m.put("Estado", e.getEstado());
        m.put("Abonos extraordinarios reducen plazo", e.getReducePlazo());
        m.putAll(rules.calcCredito(e));
        return m;
    }

    @Transactional
    public CreditoDTO create(CreditoDTO dto) {
        Credito e = new Credito();
        apply(dto, e);
        rules.onCredito(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Credito", e.getId());
        return toDto(e);
    }

    @Transactional
    public CreditoDTO update(Long id, CreditoDTO dto) {
        Credito e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCredito(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Credito", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Credito", id);
    }

    private Credito get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Credito", id));
    }

    private void apply(CreditoDTO dto, Credito e) {
        Opciones.validar("Tipo", dto.getTipo(), "libre inversi\u00f3n", "libranza", "veh\u00edculo", "vivienda");
        e.setTipo(dto.getTipo());
        e.setMonto(dto.getMonto());
        e.setPlazoMeses(dto.getPlazoMeses());
        e.setTasaEa(dto.getTasaEa());
        e.setFechaDesembolso(dto.getFechaDesembolso());
        Opciones.validar("Estado", dto.getEstado(), "al d\u00eda", "en estudio", "aprobado", "en mora", "pagado");
        e.setEstado(dto.getEstado());
        e.setSoporte(dto.getSoporte());
        e.setReducePlazo(dto.getReducePlazo());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private CreditoDTO toDto(Credito e) {
        CreditoDTO d = mapper.map(e, CreditoDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
