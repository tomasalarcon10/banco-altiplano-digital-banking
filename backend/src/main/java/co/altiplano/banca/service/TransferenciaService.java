package co.altiplano.banca.service;

import co.altiplano.banca.dto.TransferenciaDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Transferencia;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransferenciaService {
    private final TransferenciaRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public TransferenciaService(TransferenciaRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<TransferenciaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<TransferenciaDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public TransferenciaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcTransferencia(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Transferencia e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Cuenta origen", e.getOrigen());
        m.put("Destino (cuenta o llave)", e.getDestino());
        m.put("Valor", e.getValor());
        m.put("Descripción", e.getDescripcion());
        m.put("Tipo", e.getTipo());
        m.put("Fecha programada", e.getFechaProgramada());
        m.put("Frecuencia", e.getFrecuencia());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcTransferencia(e));
        return m;
    }

    @Transactional
    public TransferenciaDTO create(TransferenciaDTO dto) {
        Transferencia e = new Transferencia();
        apply(dto, e);
        rules.onTransferencia(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Transferencia", e.getId());
        return toDto(e);
    }

    @Transactional
    public TransferenciaDTO update(Long id, TransferenciaDTO dto) {
        Transferencia e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onTransferencia(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Transferencia", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Transferencia", id);
    }

    private Transferencia get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Transferencia", id));
    }

    private void apply(TransferenciaDTO dto, Transferencia e) {
        e.setOrigen(dto.getOrigen());
        e.setDestino(dto.getDestino());
        e.setValor(dto.getValor());
        e.setDescripcion(dto.getDescripcion());
        Opciones.validar("Tipo", dto.getTipo(), "entre mis cuentas", "a terceros del banco", "a otros bancos", "Bre-B");
        e.setTipo(dto.getTipo());
        e.setFechaProgramada(dto.getFechaProgramada());
        Opciones.validar("Frecuencia", dto.getFrecuencia(), "\u00fanica", "semanal", "mensual");
        e.setFrecuencia(dto.getFrecuencia());
        Opciones.validar("Estado", dto.getEstado(), "procesada", "programada", "rechazada", "reversada");
        e.setEstado(dto.getEstado());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private TransferenciaDTO toDto(Transferencia e) {
        TransferenciaDTO d = mapper.map(e, TransferenciaDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
