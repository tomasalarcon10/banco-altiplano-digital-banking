package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Tarjeta extends BaseEntity {
    private String franquicia;
    private String tipo;
    private String ultimos4;
    private String diseno;
    private LocalDate vencimiento;
    @Column(precision = 19, scale = 4)
    private BigDecimal cupoTotal;
    @Column(precision = 19, scale = 4)
    private BigDecimal cupoDisponible;
    @Column(precision = 19, scale = 4)
    private BigDecimal tasaEa;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public String getFranquicia() { return franquicia; }
    public void setFranquicia(String v) { this.franquicia = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getUltimos4() { return ultimos4; }
    public void setUltimos4(String v) { this.ultimos4 = v; }
    public String getDiseno() { return diseno; }
    public void setDiseno(String v) { this.diseno = v; }
    public LocalDate getVencimiento() { return vencimiento; }
    public void setVencimiento(LocalDate v) { this.vencimiento = v; }
    public BigDecimal getCupoTotal() { return cupoTotal; }
    public void setCupoTotal(BigDecimal v) { this.cupoTotal = v; }
    public BigDecimal getCupoDisponible() { return cupoDisponible; }
    public void setCupoDisponible(BigDecimal v) { this.cupoDisponible = v; }
    public BigDecimal getTasaEa() { return tasaEa; }
    public void setTasaEa(BigDecimal v) { this.tasaEa = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente v) { this.cliente = v; }
}
