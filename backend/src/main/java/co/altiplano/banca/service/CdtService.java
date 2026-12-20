package co.altiplano.banca.service;

import co.altiplano.banca.dto.CdtDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Cdt;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CdtService {
    private final CdtRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CdtService(CdtRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CdtDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CdtDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CdtDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCdt(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Cdt e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Monto", e.getMonto());
        m.put("Plazo (días)", e.getPlazoDias());
        m.put("Tasa efectiva anual", e.getTasaEa());
        m.put("Fecha de apertura", e.getFechaApertura());
        m.put("Fecha de vencimiento", e.getFechaVencimiento());
        m.put("Renovación automática", e.getRenovacionAutomatica());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcCdt(e));
        return m;
    }

    @Transactional
    public CdtDTO create(CdtDTO dto) {
        Cdt e = new Cdt();
        apply(dto, e);
        rules.onCdt(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Cdt", e.getId());
        return toDto(e);
    }

    @Transactional
    public CdtDTO update(Long id, CdtDTO dto) {
        Cdt e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCdt(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Cdt", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Cdt", id);
    }

    private Cdt get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Cdt", id));
    }

    private void apply(CdtDTO dto, Cdt e) {
        e.setMonto(dto.getMonto());
        e.setPlazoDias(dto.getPlazoDias());
        e.setTasaEa(dto.getTasaEa());
        e.setFechaApertura(dto.getFechaApertura());
        e.setFechaVencimiento(dto.getFechaVencimiento());
        e.setRenovacionAutomatica(dto.getRenovacionAutomatica());
        Opciones.validar("Estado", dto.getEstado(), "vigente", "redimido", "renovado");
        e.setEstado(dto.getEstado());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private CdtDTO toDto(Cdt e) {
        CdtDTO d = mapper.map(e, CdtDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
