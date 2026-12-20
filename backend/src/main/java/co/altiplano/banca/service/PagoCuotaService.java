package co.altiplano.banca.service;

import co.altiplano.banca.dto.PagoCuotaDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.PagoCuota;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class PagoCuotaService {
    private final PagoCuotaRepository repo;
    private final CuotaCreditoRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public PagoCuotaService(PagoCuotaRepository repo, CuotaCreditoRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<PagoCuotaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<PagoCuotaDTO> findByParent(Long parentId) {
        return repo.findByCuotaCreditoId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PagoCuotaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcPagoCuota(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        PagoCuota e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Fecha", e.getFecha());
        m.put("Valor", e.getValor());
        m.put("Canal", e.getCanal());
        m.putAll(rules.calcPagoCuota(e));
        return m;
    }

    @Transactional
    public PagoCuotaDTO create(PagoCuotaDTO dto) {
        PagoCuota e = new PagoCuota();
        apply(dto, e);
        rules.onPagoCuota(e, true);
        e = repo.save(e);
        audit.log("CREAR", "PagoCuota", e.getId());
        return toDto(e);
    }

    @Transactional
    public PagoCuotaDTO update(Long id, PagoCuotaDTO dto) {
        PagoCuota e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onPagoCuota(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "PagoCuota", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "PagoCuota", id);
    }

    private PagoCuota get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("PagoCuota", id));
    }

    private void apply(PagoCuotaDTO dto, PagoCuota e) {
        e.setFecha(dto.getFecha());
        e.setValor(dto.getValor());
        Opciones.validar("Canal", dto.getCanal(), "app", "sucursal virtual", "oficina", "d\u00e9bito autom\u00e1tico");
        e.setCanal(dto.getCanal());
        if (dto.getCuotaCreditoId() == null) throw new BusinessException("REQ", "CuotaCredito");
        e.setCuotaCredito(parentRepo.findById(dto.getCuotaCreditoId()).orElseThrow(() -> new NotFoundException("CuotaCredito", dto.getCuotaCreditoId())));
    }

    private PagoCuotaDTO toDto(PagoCuota e) {
        PagoCuotaDTO d = mapper.map(e, PagoCuotaDTO.class);
        if (e.getCuotaCredito() != null) d.setCuotaCreditoId(e.getCuotaCredito().getId());
        return d;
    }
}
