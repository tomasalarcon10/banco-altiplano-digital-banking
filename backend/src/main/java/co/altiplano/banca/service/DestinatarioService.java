package co.altiplano.banca.service;

import co.altiplano.banca.dto.DestinatarioDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Destinatario;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DestinatarioService {
    private final DestinatarioRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public DestinatarioService(DestinatarioRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<DestinatarioDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<DestinatarioDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public DestinatarioDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcDestinatario(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Destinatario e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Alias", e.getAlias());
        m.put("Banco", e.getBanco());
        m.put("Tipo", e.getTipoCuenta());
        m.put("Número de cuenta o llave", e.getNumeroCuenta());
        m.put("Fecha de inscripción", e.getFechaInscripcion());
        m.putAll(rules.calcDestinatario(e));
        return m;
    }

    @Transactional
    public DestinatarioDTO create(DestinatarioDTO dto) {
        Destinatario e = new Destinatario();
        apply(dto, e);
        rules.onDestinatario(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Destinatario", e.getId());
        return toDto(e);
    }

    @Transactional
    public DestinatarioDTO update(Long id, DestinatarioDTO dto) {
        Destinatario e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onDestinatario(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Destinatario", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Destinatario", id);
    }

    private Destinatario get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Destinatario", id));
    }

    private void apply(DestinatarioDTO dto, Destinatario e) {
        e.setAlias(dto.getAlias());
        e.setBanco(dto.getBanco());
        Opciones.validar("Tipo", dto.getTipoCuenta(), "ahorros", "corriente", "llave Bre-B");
        e.setTipoCuenta(dto.getTipoCuenta());
        e.setNumeroCuenta(dto.getNumeroCuenta());
        e.setFoto(dto.getFoto());
        e.setFechaInscripcion(dto.getFechaInscripcion());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private DestinatarioDTO toDto(Destinatario e) {
        DestinatarioDTO d = mapper.map(e, DestinatarioDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
