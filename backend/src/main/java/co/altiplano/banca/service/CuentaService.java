package co.altiplano.banca.service;

import co.altiplano.banca.dto.CuentaDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Cuenta;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CuentaService {
    private final CuentaRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CuentaService(CuentaRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CuentaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CuentaDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CuentaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCuenta(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Cuenta e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Número", e.getNumero());
        m.put("Tipo", e.getTipo());
        m.put("Fecha de apertura", e.getFechaApertura());
        m.put("Saldo disponible", e.getSaldoDisponible());
        m.put("Saldo en canje", e.getSaldoCanje());
        m.put("Exenta de GMF (4x1000)", e.getExentaGmf());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcCuenta(e));
        return m;
    }

    @Transactional
    public CuentaDTO create(CuentaDTO dto) {
        Cuenta e = new Cuenta();
        apply(dto, e);
        rules.onCuenta(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Cuenta", e.getId());
        return toDto(e);
    }

    @Transactional
    public CuentaDTO update(Long id, CuentaDTO dto) {
        Cuenta e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCuenta(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Cuenta", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Cuenta", id);
    }

    private Cuenta get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Cuenta", id));
    }

    private void apply(CuentaDTO dto, Cuenta e) {
        e.setNumero(dto.getNumero());
        Opciones.validar("Tipo", dto.getTipo(), "ahorros", "corriente");
        e.setTipo(dto.getTipo());
        e.setFechaApertura(dto.getFechaApertura());
        e.setSaldoDisponible(dto.getSaldoDisponible());
        e.setSaldoCanje(dto.getSaldoCanje());
        e.setExentaGmf(dto.getExentaGmf());
        Opciones.validar("Estado", dto.getEstado(), "activa", "embargada", "inactiva", "cancelada");
        e.setEstado(dto.getEstado());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private CuentaDTO toDto(Cuenta e) {
        CuentaDTO d = mapper.map(e, CuentaDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
