package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TransferenciaDTO {
    private Long id;
    private Long version;
    private String origen;
    private String destino;
    private BigDecimal valor;
    private String descripcion;
    private String tipo;
    private LocalDate fechaProgramada;
    private String frecuencia;
    private String estado;
    private Long clienteId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getOrigen() { return origen; }
    public void setOrigen(String v) { this.origen = v; }
    public String getDestino() { return destino; }
    public void setDestino(String v) { this.destino = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public LocalDate getFechaProgramada() { return fechaProgramada; }
    public void setFechaProgramada(LocalDate v) { this.fechaProgramada = v; }
    public String getFrecuencia() { return frecuencia; }
    public void setFrecuencia(String v) { this.frecuencia = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long v) { this.clienteId = v; }
}
