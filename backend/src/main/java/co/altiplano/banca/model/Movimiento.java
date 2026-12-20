package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Movimiento extends BaseEntity {
    private LocalDateTime fecha;
    private String descripcion;
    private String tipo;
    private String canal;
    @Column(precision = 19, scale = 4)
    private BigDecimal valor;
    @Column(precision = 19, scale = 4)
    private BigDecimal saldoResultante;
    private String referencia;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cuenta_id")
    private Cuenta cuenta;

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime v) { this.fecha = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getCanal() { return canal; }
    public void setCanal(String v) { this.canal = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public BigDecimal getSaldoResultante() { return saldoResultante; }
    public void setSaldoResultante(BigDecimal v) { this.saldoResultante = v; }
    public String getReferencia() { return referencia; }
    public void setReferencia(String v) { this.referencia = v; }
    public Cuenta getCuenta() { return cuenta; }
    public void setCuenta(Cuenta v) { this.cuenta = v; }
}
