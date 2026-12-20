package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class DispositivoDTO {
    private Long id;
    private Long version;
    private String nombreEquipo;
    private String sistemaOperativo;
    private LocalDateTime fechaInscripcion;
    private LocalDateTime ultimaConexion;
    private String estado;
    private Long clienteId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNombreEquipo() { return nombreEquipo; }
    public void setNombreEquipo(String v) { this.nombreEquipo = v; }
    public String getSistemaOperativo() { return sistemaOperativo; }
    public void setSistemaOperativo(String v) { this.sistemaOperativo = v; }
    public LocalDateTime getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(LocalDateTime v) { this.fechaInscripcion = v; }
    public LocalDateTime getUltimaConexion() { return ultimaConexion; }
    public void setUltimaConexion(LocalDateTime v) { this.ultimaConexion = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long v) { this.clienteId = v; }
}
