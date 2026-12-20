package co.altiplano.banca.service;

import co.altiplano.banca.dto.PagoFacturaDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.PagoFactura;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class PagoFacturaService {
    private final PagoFacturaRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public PagoFacturaService(PagoFacturaRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<PagoFacturaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<PagoFacturaDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PagoFacturaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcPagoFactura(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        PagoFactura e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Convenio", e.getConvenio());
        m.put("Referencia", e.getReferencia());
        m.put("Valor", e.getValor());
        m.put("Fecha de vencimiento", e.getFechaVencimiento());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcPagoFactura(e));
        return m;
    }

    @Transactional
    public PagoFacturaDTO create(PagoFacturaDTO dto) {
        PagoFactura e = new PagoFactura();
        apply(dto, e);
        rules.onPagoFactura(e, true);
        e = repo.save(e);
        audit.log("CREAR", "PagoFactura", e.getId());
        return toDto(e);
    }

    @Transactional
    public PagoFacturaDTO update(Long id, PagoFacturaDTO dto) {
        PagoFactura e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onPagoFactura(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "PagoFactura", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "PagoFactura", id);
    }

    private PagoFactura get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("PagoFactura", id));
    }

    private void apply(PagoFacturaDTO dto, PagoFactura e) {
        e.setConvenio(dto.getConvenio());
        e.setReferencia(dto.getReferencia());
        e.setValor(dto.getValor());
        e.setFechaVencimiento(dto.getFechaVencimiento());
        Opciones.validar("Estado", dto.getEstado(), "pagada", "pendiente");
        e.setEstado(dto.getEstado());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private PagoFacturaDTO toDto(PagoFactura e) {
        PagoFacturaDTO d = mapper.map(e, PagoFacturaDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
