package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SolicitudDTO {
    private Long id;
    private Long version;
    private String tipo;
    private String descripcion;
    private LocalDate fecha;
    private String asesor;
    private String estado;
    private String respuesta;
    private LocalDate fechaCierre;
    private String adjunto;
    private Long clienteId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public String getAsesor() { return asesor; }
    public void setAsesor(String v) { this.asesor = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public String getRespuesta() { return respuesta; }
    public void setRespuesta(String v) { this.respuesta = v; }
    public LocalDate getFechaCierre() { return fechaCierre; }
    public void setFechaCierre(LocalDate v) { this.fechaCierre = v; }
    public String getAdjunto() { return adjunto; }
    public void setAdjunto(String v) { this.adjunto = v; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long v) { this.clienteId = v; }
}
