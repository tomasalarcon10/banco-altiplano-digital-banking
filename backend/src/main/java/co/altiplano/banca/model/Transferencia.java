package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Transferencia extends BaseEntity {
    private String origen;
    private String destino;
    @Column(precision = 19, scale = 4)
    private BigDecimal valor;
    private String descripcion;
    private String tipo;
    private LocalDate fechaProgramada;
    private String frecuencia;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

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
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente v) { this.cliente = v; }
}
