package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class CuotaCompra extends BaseEntity {
    private Integer numero;
    @Column(precision = 19, scale = 4)
    private BigDecimal capital;
    @Column(precision = 19, scale = 4)
    private BigDecimal interes;
    private LocalDate fechaCobro;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compra_id")
    private Compra compra;

    public Integer getNumero() { return numero; }
    public void setNumero(Integer v) { this.numero = v; }
    public BigDecimal getCapital() { return capital; }
    public void setCapital(BigDecimal v) { this.capital = v; }
    public BigDecimal getInteres() { return interes; }
    public void setInteres(BigDecimal v) { this.interes = v; }
    public LocalDate getFechaCobro() { return fechaCobro; }
    public void setFechaCobro(LocalDate v) { this.fechaCobro = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Compra getCompra() { return compra; }
    public void setCompra(Compra v) { this.compra = v; }
}
