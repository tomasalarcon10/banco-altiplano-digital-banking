package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Cdt extends BaseEntity {
    @Column(precision = 19, scale = 4)
    private BigDecimal monto;
    private Integer plazoDias;
    @Column(precision = 19, scale = 4)
    private BigDecimal tasaEa;
    private LocalDate fechaApertura;
    private LocalDate fechaVencimiento;
    private Boolean renovacionAutomatica;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal v) { this.monto = v; }
    public Integer getPlazoDias() { return plazoDias; }
    public void setPlazoDias(Integer v) { this.plazoDias = v; }
    public BigDecimal getTasaEa() { return tasaEa; }
    public void setTasaEa(BigDecimal v) { this.tasaEa = v; }
    public LocalDate getFechaApertura() { return fechaApertura; }
    public void setFechaApertura(LocalDate v) { this.fechaApertura = v; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate v) { this.fechaVencimiento = v; }
    public Boolean getRenovacionAutomatica() { return renovacionAutomatica; }
    public void setRenovacionAutomatica(Boolean v) { this.renovacionAutomatica = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente v) { this.cliente = v; }
}
