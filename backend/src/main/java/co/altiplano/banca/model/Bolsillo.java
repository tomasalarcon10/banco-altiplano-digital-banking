package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Bolsillo extends BaseEntity {
    private String nombre;
    private String icono;
    @Column(precision = 19, scale = 4)
    private BigDecimal meta;
    private LocalDate fechaMeta;
    @Column(precision = 19, scale = 4)
    private BigDecimal saldo;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cuenta_id")
    private Cuenta cuenta;

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getIcono() { return icono; }
    public void setIcono(String v) { this.icono = v; }
    public BigDecimal getMeta() { return meta; }
    public void setMeta(BigDecimal v) { this.meta = v; }
    public LocalDate getFechaMeta() { return fechaMeta; }
    public void setFechaMeta(LocalDate v) { this.fechaMeta = v; }
    public BigDecimal getSaldo() { return saldo; }
    public void setSaldo(BigDecimal v) { this.saldo = v; }
    public Cuenta getCuenta() { return cuenta; }
    public void setCuenta(Cuenta v) { this.cuenta = v; }
}
