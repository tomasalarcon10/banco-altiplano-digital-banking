package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Compra extends BaseEntity {
    private String comercio;
    private String categoria;
    private String ciudad;
    private LocalDateTime fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal valor;
    private Integer cuotas;
    private Boolean internacional;
    @Column(precision = 19, scale = 4)
    private BigDecimal tasaEa;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tarjeta_id")
    private Tarjeta tarjeta;

    public String getComercio() { return comercio; }
    public void setComercio(String v) { this.comercio = v; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String v) { this.categoria = v; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String v) { this.ciudad = v; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime v) { this.fecha = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public Integer getCuotas() { return cuotas; }
    public void setCuotas(Integer v) { this.cuotas = v; }
    public Boolean getInternacional() { return internacional; }
    public void setInternacional(Boolean v) { this.internacional = v; }
    public BigDecimal getTasaEa() { return tasaEa; }
    public void setTasaEa(BigDecimal v) { this.tasaEa = v; }
    public Tarjeta getTarjeta() { return tarjeta; }
    public void setTarjeta(Tarjeta v) { this.tarjeta = v; }
}
