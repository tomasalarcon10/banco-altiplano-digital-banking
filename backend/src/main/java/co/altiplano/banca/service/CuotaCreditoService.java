package co.altiplano.banca.service;

import co.altiplano.banca.dto.CuotaCreditoDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.CuotaCredito;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CuotaCreditoService {
    private final CuotaCreditoRepository repo;
    private final CreditoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CuotaCreditoService(CuotaCreditoRepository repo, CreditoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CuotaCreditoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CuotaCreditoDTO> findByParent(Long parentId) {
        return repo.findByCreditoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CuotaCreditoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCuotaCredito(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        CuotaCredito e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Número", e.getNumero());
        m.put("Fecha", e.getFecha());
        m.put("Capital", e.getCapital());
        m.put("Interés", e.getInteres());
        m.put("Seguro", e.getSeguro());
        m.put("Saldo después del pago", e.getSaldoDespues());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcCuotaCredito(e));
        return m;
    }

    @Transactional
    public CuotaCreditoDTO create(CuotaCreditoDTO dto) {
        CuotaCredito e = new CuotaCredito();
        apply(dto, e);
        rules.onCuotaCredito(e, true);
        e = repo.save(e);
        audit.log("CREAR", "CuotaCredito", e.getId());
        return toDto(e);
    }

    @Transactional
    public CuotaCreditoDTO update(Long id, CuotaCreditoDTO dto) {
        CuotaCredito e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCuotaCredito(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "CuotaCredito", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "CuotaCredito", id);
    }

    private CuotaCredito get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("CuotaCredito", id));
    }

    private void apply(CuotaCreditoDTO dto, CuotaCredito e) {
        e.setNumero(dto.getNumero());
        e.setFecha(dto.getFecha());
        e.setCapital(dto.getCapital());
        e.setInteres(dto.getInteres());
        e.setSeguro(dto.getSeguro());
        e.setSaldoDespues(dto.getSaldoDespues());
        Opciones.validar("Estado", dto.getEstado(), "pagada", "pendiente", "vencida");
        e.setEstado(dto.getEstado());
        if (dto.getCreditoId() == null) throw new BusinessException("REQ", "Credito");
        e.setCredito(parentRepo.findById(dto.getCreditoId()).orElseThrow(() -> new NotFoundException("Credito", dto.getCreditoId())));
    }

    private CuotaCreditoDTO toDto(CuotaCredito e) {
        CuotaCreditoDTO d = mapper.map(e, CuotaCreditoDTO.class);
        if (e.getCredito() != null) d.setCreditoId(e.getCredito().getId());
        return d;
    }
}
