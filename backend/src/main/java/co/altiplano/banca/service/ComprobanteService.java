package co.altiplano.banca.service;

import co.altiplano.banca.dto.ComprobanteDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Comprobante;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ComprobanteService {
    private final ComprobanteRepository repo;
    private final TransferenciaRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ComprobanteService(ComprobanteRepository repo, TransferenciaRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ComprobanteDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ComprobanteDTO> findByParent(Long parentId) {
        return repo.findByTransferenciaId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ComprobanteDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcComprobante(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Comprobante e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Número único", e.getNumero());
        m.put("Fecha", e.getFecha());
        m.putAll(rules.calcComprobante(e));
        return m;
    }

    @Transactional
    public ComprobanteDTO create(ComprobanteDTO dto) {
        Comprobante e = new Comprobante();
        apply(dto, e);
        rules.onComprobante(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Comprobante", e.getId());
        return toDto(e);
    }

    @Transactional
    public ComprobanteDTO update(Long id, ComprobanteDTO dto) {
        Comprobante e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onComprobante(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Comprobante", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Comprobante", id);
    }

    private Comprobante get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Comprobante", id));
    }

    private void apply(ComprobanteDTO dto, Comprobante e) {
        e.setNumero(dto.getNumero());
        e.setCodigoQr(dto.getCodigoQr());
        e.setFecha(dto.getFecha());
        if (dto.getTransferenciaId() == null) throw new BusinessException("REQ", "Transferencia");
        e.setTransferencia(parentRepo.findById(dto.getTransferenciaId()).orElseThrow(() -> new NotFoundException("Transferencia", dto.getTransferenciaId())));
    }

    private ComprobanteDTO toDto(Comprobante e) {
        ComprobanteDTO d = mapper.map(e, ComprobanteDTO.class);
        if (e.getTransferencia() != null) d.setTransferenciaId(e.getTransferencia().getId());
        return d;
    }
}
