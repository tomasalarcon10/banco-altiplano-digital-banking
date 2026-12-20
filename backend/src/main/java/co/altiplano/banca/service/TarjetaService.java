package co.altiplano.banca.service;

import co.altiplano.banca.dto.TarjetaDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Tarjeta;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class TarjetaService {
    private final TarjetaRepository repo;
    private final ClienteRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public TarjetaService(TarjetaRepository repo, ClienteRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<TarjetaDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<TarjetaDTO> findByParent(Long parentId) {
        return repo.findByClienteId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public TarjetaDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcTarjeta(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Tarjeta e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Franquicia", e.getFranquicia());
        m.put("Tipo", e.getTipo());
        m.put("Últimos cuatro dígitos", e.getUltimos4());
        m.put("Fecha de vencimiento", e.getVencimiento());
        m.put("Cupo total", e.getCupoTotal());
        m.put("Cupo disponible", e.getCupoDisponible());
        m.put("Tasa efectiva anual", e.getTasaEa());
        m.put("Estado", e.getEstado());
        m.putAll(rules.calcTarjeta(e));
        return m;
    }

    @Transactional
    public TarjetaDTO create(TarjetaDTO dto) {
        Tarjeta e = new Tarjeta();
        apply(dto, e);
        rules.onTarjeta(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Tarjeta", e.getId());
        return toDto(e);
    }

    @Transactional
    public TarjetaDTO update(Long id, TarjetaDTO dto) {
        Tarjeta e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onTarjeta(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Tarjeta", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Tarjeta", id);
    }

    private Tarjeta get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Tarjeta", id));
    }

    private void apply(TarjetaDTO dto, Tarjeta e) {
        Opciones.validar("Franquicia", dto.getFranquicia(), "Visa", "Mastercard", "American Express");
        e.setFranquicia(dto.getFranquicia());
        Opciones.validar("Tipo", dto.getTipo(), "cr\u00e9dito", "d\u00e9bito");
        e.setTipo(dto.getTipo());
        e.setUltimos4(dto.getUltimos4());
        e.setDiseno(dto.getDiseno());
        e.setVencimiento(dto.getVencimiento());
        e.setCupoTotal(dto.getCupoTotal());
        e.setCupoDisponible(dto.getCupoDisponible());
        e.setTasaEa(dto.getTasaEa());
        Opciones.validar("Estado", dto.getEstado(), "activa", "bloqueada temporalmente", "bloqueada definitivamente", "cancelada");
        e.setEstado(dto.getEstado());
        if (dto.getClienteId() == null) throw new BusinessException("REQ", "Cliente");
        e.setCliente(parentRepo.findById(dto.getClienteId()).orElseThrow(() -> new NotFoundException("Cliente", dto.getClienteId())));
    }

    private TarjetaDTO toDto(Tarjeta e) {
        TarjetaDTO d = mapper.map(e, TarjetaDTO.class);
        if (e.getCliente() != null) d.setClienteId(e.getCliente().getId());
        return d;
    }
}
