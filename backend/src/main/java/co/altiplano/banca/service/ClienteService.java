package co.altiplano.banca.service;

import co.altiplano.banca.dto.ClienteDTO;
import co.altiplano.banca.exception.*;
import co.altiplano.banca.model.Cliente;
import co.altiplano.banca.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ClienteService {
    private final ClienteRepository repo;
    private final BusinessRules rules;
    private final AuditService audit;
    private final ModelMapper mapper;

    public ClienteService(ClienteRepository repo, BusinessRules rules, AuditService audit, ModelMapper mapper) {
        this.repo = repo;
        this.rules = rules;
        this.audit = audit;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ClienteDTO findById(Long id) {
        return toDto(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> calc(Long id) {
        return rules.calcCliente(get(id));
    }

    @Transactional(readOnly = true)
    public Map<String, Object> ficha(Long id) {
        Cliente e = get(id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Id", e.getId());
        m.put("Nombre", e.getNombre());
        m.put("Tipo de documento", e.getTipoDocumento());
        m.put("Número de documento", e.getNumeroDocumento());
        m.put("Fecha de nacimiento", e.getFechaNacimiento());
        m.put("Celular", e.getCelular());
        m.put("Correo", e.getCorreo());
        m.put("Dirección", e.getDireccion());
        m.put("Segmento", e.getSegmento());
        m.put("Estado", e.getEstado());
        m.put("Ingresos mensuales", e.getIngresosMensuales());
        m.put("Límite diario de transferencias", e.getLimiteDiario());
        m.put("Perfil de riesgo", e.getPerfilRiesgo());
        m.putAll(rules.calcCliente(e));
        return m;
    }

    @Transactional
    public ClienteDTO create(ClienteDTO dto) {
        Cliente e = new Cliente();
        apply(dto, e);
        rules.onCliente(e, true);
        e = repo.save(e);
        audit.log("CREAR", "Cliente", e.getId());
        return toDto(e);
    }

    @Transactional
    public ClienteDTO update(Long id, ClienteDTO dto) {
        Cliente e = get(id);
        if (dto.getVersion() != null && !dto.getVersion().equals(e.getVersion())) throw new ConflictException("VERSION");
        apply(dto, e);
        rules.onCliente(e, false);
        e = repo.save(e);
        audit.log("ACTUALIZAR", "Cliente", e.getId());
        return toDto(e);
    }

    @Transactional
    public void delete(Long id) {
        repo.delete(get(id));
        repo.flush();
        audit.log("ELIMINAR", "Cliente", id);
    }

    private Cliente get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Cliente", id));
    }

    private void apply(ClienteDTO dto, Cliente e) {
        e.setNombre(dto.getNombre());
        Opciones.validar("Tipo de documento", dto.getTipoDocumento(), "CC", "CE", "PA");
        e.setTipoDocumento(dto.getTipoDocumento());
        e.setNumeroDocumento(dto.getNumeroDocumento());
        e.setFoto(dto.getFoto());
        e.setFechaNacimiento(dto.getFechaNacimiento());
        e.setCelular(dto.getCelular());
        e.setCorreo(dto.getCorreo());
        e.setDireccion(dto.getDireccion());
        Opciones.validar("Segmento", dto.getSegmento(), "personal", "preferencial", "emprendedor");
        e.setSegmento(dto.getSegmento());
        Opciones.validar("Estado", dto.getEstado(), "activo", "bloqueado", "inactivo");
        e.setEstado(dto.getEstado());
        e.setIngresosMensuales(dto.getIngresosMensuales());
        e.setLimiteDiario(dto.getLimiteDiario());
        Opciones.validar("Perfil de riesgo", dto.getPerfilRiesgo(), "conservador", "moderado", "agresivo");
        e.setPerfilRiesgo(dto.getPerfilRiesgo());
    }

    private ClienteDTO toDto(Cliente e) {
        ClienteDTO d = mapper.map(e, ClienteDTO.class);
        return d;
    }
}
