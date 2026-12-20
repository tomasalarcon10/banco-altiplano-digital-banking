package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Cuenta extends BaseEntity {
    private String numero;
    private String tipo;
    private LocalDate fechaApertura;
    @Column(precision = 19, scale = 4)
    private BigDecimal saldoDisponible;
    @Column(precision = 19, scale = 4)
    private BigDecimal saldoCanje;
    private Boolean exentaGmf;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public String getNumero() { return numero; }
    public void setNumero(String v) { this.numero = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public LocalDate getFechaApertura() { return fechaApertura; }
    public void setFechaApertura(LocalDate v) { this.fechaApertura = v; }
    public BigDecimal getSaldoDisponible() { return saldoDisponible; }
    public void setSaldoDisponible(BigDecimal v) { this.saldoDisponible = v; }
    public BigDecimal getSaldoCanje() { return saldoCanje; }
    public void setSaldoCanje(BigDecimal v) { this.saldoCanje = v; }
    public Boolean getExentaGmf() { return exentaGmf; }
    public void setExentaGmf(Boolean v) { this.exentaGmf = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente v) { this.cliente = v; }
}
