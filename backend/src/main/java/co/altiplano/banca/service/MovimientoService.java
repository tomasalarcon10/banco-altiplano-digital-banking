package co.altiplano.banca.service;

import co.altiplano.banca.dto.MovimientoDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Movimiento;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class MovimientoService {
    private final MovimientoRepository repo;
    private final CuentaRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public MovimientoService(MovimientoRepository repo, CuentaRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<MovimientoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<MovimientoDTO> findByParent(Long parentId) {
        return repo.findByCuentaId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public MovimientoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcMovimiento(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Movimiento e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Fecha y hora", e.getFecha());
        m.put("Descripción", e.getDescripcion());
        m.put("Tipo", e.getTipo());
        m.put("Canal", e.getCanal());
        m.put("Valor", e.getValor());
        m.put("Saldo resultante", e.getSaldoResultante());
        m.put("Referencia del comprobante", e.getReferencia());
        m.putAll(rules.calcMovimiento(e));
        return m;
    }

    @Transactional
    public MovimientoDTO create(MovimientoDTO dto) {
        Movimiento e = new Movimiento();
        apply(dto, e);
        rules.onMovimiento(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Movimiento", e.getId());
        return toDto(e);
    }

    @Transactional
    public MovimientoDTO update(Long id, MovimientoDTO dto) {
        Movimiento e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onMovimiento(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Movimiento", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Movimiento", id);
    }

    private Movimiento get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Movimiento", id));
    }

    private void apply(MovimientoDTO dto, Movimiento e) {
        e.setFecha(dto.getFecha());
        e.setDescripcion(dto.getDescripcion());
        Opciones.validar("Tipo", dto.getTipo(), "d\u00e9bito", "cr\u00e9dito");
        e.setTipo(dto.getTipo());
        Opciones.validar("Canal", dto.getCanal(), "app", "sucursal virtual", "cajero", "oficina", "Bre-B");
        e.setCanal(dto.getCanal());
        e.setValor(dto.getValor());
        e.setSaldoResultante(dto.getSaldoResultante());
        e.setReferencia(dto.getReferencia());
        if (dto.getCuentaId() == null) throw new BusinessException("REQ", "Cuenta");
        e.setCuenta(parentRepo.findById(dto.getCuentaId()).orElseThrow(() -> new NotFoundException("Cuenta", dto.getCuentaId())));
    }

    private MovimientoDTO toDto(Movimiento e) {
        MovimientoDTO d = mapper.map(e, MovimientoDTO.class);
        if (e.getCuenta() != null) d.setCuentaId(e.getCuenta().getId());
        return d;
    }
}
