package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Credito extends BaseEntity {
    private String tipo;
    @Column(precision = 19, scale = 4)
    private BigDecimal monto;
    private Integer plazoMeses;
    @Column(precision = 19, scale = 4)
    private BigDecimal tasaEa;
    private LocalDate fechaDesembolso;
    private String estado;
    private String soporte;
    private Boolean reducePlazo;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal v) { this.monto = v; }
    public Integer getPlazoMeses() { return plazoMeses; }
    public void setPlazoMeses(Integer v) { this.plazoMeses = v; }
    public BigDecimal getTasaEa() { return tasaEa; }
    public void setTasaEa(BigDecimal v) { this.tasaEa = v; }
    public LocalDate getFechaDesembolso() { return fechaDesembolso; }
    public void setFechaDesembolso(LocalDate v) { this.fechaDesembolso = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public String getSoporte() { return soporte; }
    public void setSoporte(String v) { this.soporte = v; }
    public Boolean getReducePlazo() { return reducePlazo; }
    public void setReducePlazo(Boolean v) { this.reducePlazo = v; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente v) { this.cliente = v; }
}
