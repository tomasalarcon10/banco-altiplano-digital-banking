package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Solicitud extends BaseEntity {
    private String tipo;
    @Column(length = 2000)
    private String descripcion;
    private LocalDate fecha;
    private String asesor;
    private String estado;
    @Column(length = 2000)
    private String respuesta;
    private LocalDate fechaCierre;
    private String adjunto;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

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
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente v) { this.cliente = v; }
}
