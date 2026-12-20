package co.altiplano.banca.service;

import co.altiplano.banca.dto.CompraDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Compra;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CompraService {
    private final CompraRepository repo;
    private final TarjetaRepository parentRepo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public CompraService(CompraRepository repo, TarjetaRepository parentRepo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.parentRepo = parentRepo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CompraDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CompraDTO> findByParent(Long parentId) {
        return repo.findByTarjetaId(parentId).stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CompraDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCompra(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Compra e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Comercio", e.getComercio());
        m.put("Categoría", e.getCategoria());
        m.put("Ciudad", e.getCiudad());
        m.put("Fecha", e.getFecha());
        m.put("Valor", e.getValor());
        m.put("Número de cuotas", e.getCuotas());
        m.put("Compra internacional", e.getInternacional());
        m.put("Tasa efectiva anual", e.getTasaEa());
        m.putAll(rules.calcCompra(e));
        return m;
    }

    @Transactional
    public CompraDTO create(CompraDTO dto) {
        Compra e = new Compra();
        apply(dto, e);
        rules.onCompra(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Compra", e.getId());
        return toDto(e);
    }

    @Transactional
    public CompraDTO update(Long id, CompraDTO dto) {
        Compra e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCompra(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Compra", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Compra", id);
    }

    private Compra get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Compra", id));
    }

    private void apply(CompraDTO dto, Compra e) {
        e.setComercio(dto.getComercio());
        Opciones.validar("Categoría", dto.getCategoria(), "mercado", "restaurantes", "viajes", "tecnolog\u00eda", "salud", "otros");
        e.setCategoria(dto.getCategoria());
        e.setCiudad(dto.getCiudad());
        e.setFecha(dto.getFecha());
        e.setValor(dto.getValor());
        e.setCuotas(dto.getCuotas());
        e.setInternacional(dto.getInternacional());
        e.setTasaEa(dto.getTasaEa());
        if (dto.getTarjetaId() == null) throw new BusinessException("REQ", "Tarjeta");
        e.setTarjeta(parentRepo.findById(dto.getTarjetaId()).orElseThrow(() -> new NotFoundException("Tarjeta", dto.getTarjetaId())));
    }

    private CompraDTO toDto(Compra e) {
        CompraDTO d = mapper.map(e, CompraDTO.class);
        if (e.getTarjeta() != null) d.setTarjetaId(e.getTarjeta().getId());
        return d;
    }
}
