package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class CuotaCredito extends BaseEntity {
    private Integer numero;
    private LocalDate fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal capital;
    @Column(precision = 19, scale = 4)
    private BigDecimal interes;
    @Column(precision = 19, scale = 4)
    private BigDecimal seguro;
    @Column(precision = 19, scale = 4)
    private BigDecimal saldoDespues;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "credito_id")
    private Credito credito;

    public Integer getNumero() { return numero; }
    public void setNumero(Integer v) { this.numero = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getCapital() { return capital; }
    public void setCapital(BigDecimal v) { this.capital = v; }
    public BigDecimal getInteres() { return interes; }
    public void setInteres(BigDecimal v) { this.interes = v; }
    public BigDecimal getSeguro() { return seguro; }
    public void setSeguro(BigDecimal v) { this.seguro = v; }
    public BigDecimal getSaldoDespues() { return saldoDespues; }
    public void setSaldoDespues(BigDecimal v) { this.saldoDespues = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Credito getCredito() { return credito; }
    public void setCredito(Credito v) { this.credito = v; }
}
