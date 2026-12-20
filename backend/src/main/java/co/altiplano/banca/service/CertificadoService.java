package co.altiplano.banca.service;

import co.altiplano.banca.dto.CertificadoDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Certificado;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CertificadoService {
    private final CertificadoRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CertificadoService(CertificadoRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CertificadoDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CertificadoDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CertificadoDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCertificado(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Certificado e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Tipo", e.getTipo());
        m.put("Fecha de solicitud", e.getFecha());
        m.put("Observaciones", e.getObservaciones());
        m.putAll(rules.calcCertificado(e));
        return m;
    }

    @Transactional
    public CertificadoDTO create(CertificadoDTO dto) {
        Certificado e = new Certificado();
        apply(dto, e);
        rules.onCertificado(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Certificado", e.getId());
        return toDto(e);
    }

    @Transactional
    public CertificadoDTO update(Long id, CertificadoDTO dto) {
        Certificado e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCertificado(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Certificado", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Certificado", id);
    }

    private Certificado get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Certificado", id));
    }

    private void apply(CertificadoDTO dto, Certificado e) {
        Opciones.validar("Tipo", dto.getTipo(), "bancario", "retenci\u00f3n en la fuente", "de saldos", "paz y salvo");
        e.setTipo(dto.getTipo());
        e.setFecha(dto.getFecha());
        e.setSello(dto.getSello());
        e.setObservaciones(dto.getObservaciones());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private CertificadoDTO toDto(Certificado e) {
        CertificadoDTO d = mapper.map(e, CertificadoDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
