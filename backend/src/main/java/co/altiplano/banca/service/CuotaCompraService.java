package co.altiplano.banca.service;

import co.altiplano.banca.dto.CuotaCompraDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.CuotaCompra;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CuotaCompraService {
    private final CuotaCompraRepository repo;
    private final CompraRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CuotaCompraService(CuotaCompraRepository repo, CompraRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CuotaCompraDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CuotaCompraDTO> findByParent(Long parentId) {
        return repo.findByCompraId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CuotaCompraDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCuotaCompra(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        CuotaCompra e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Número", e.getNumero());
        m.put("Capital", e.getCapital());
        m.put("Interés", e.getInteres());
        m.put("Fecha de cobro", e.getFechaCobro());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcCuotaCompra(e));
        return m;
    }

    @Transactional
    public CuotaCompraDTO create(CuotaCompraDTO dto) {
        CuotaCompra e = new CuotaCompra();
        apply(dto, e);
        rules.onCuotaCompra(e, true);
        e = repo.save(e);
        audit.log("CREAR", "CuotaCompra", e.getId());
        return toDto(e);
    }

    @Transactional
    public CuotaCompraDTO update(Long id, CuotaCompraDTO dto) {
        CuotaCompra e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCuotaCompra(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "CuotaCompra", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "CuotaCompra", id);
    }

    private CuotaCompra get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("CuotaCompra", id));
    }

    private void apply(CuotaCompraDTO dto, CuotaCompra e) {
        e.setNumero(dto.getNumero());
        e.setCapital(dto.getCapital());
        e.setInteres(dto.getInteres());
        e.setFechaCobro(dto.getFechaCobro());
        Opciones.validar("Estado", dto.getEstado(), "pendiente", "pagada");
        e.setEstado(dto.getEstado());
        if (dto.getCompraId() == null) throw new BusinessException("REQ", "Compra");
        e.setCompra(parentRepo.findById(dto.getCompraId()).orElseThrow(() -> new NotFoundException("Compra", dto.getCompraId())));
    }

    private CuotaCompraDTO toDto(CuotaCompra e) {
        CuotaCompraDTO d = mapper.map(e, CuotaCompraDTO.class);
        if (e.getCompra() != null) d.setCompraId(e.getCompra().getId());
        return d;
    }
}
