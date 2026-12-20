package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class ParticipacionFondo extends BaseEntity {
    private String fondo;
    private String perfilRiesgo;
    private String imagen;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorUnidad;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorUnidad30;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorUnidad365;
    @Column(precision = 19, scale = 4)
    private BigDecimal unidades;
    private Boolean advertenciaAceptada;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public String getFondo() { return fondo; }
    public void setFondo(String v) { this.fondo = v; }
    public String getPerfilRiesgo() { return perfilRiesgo; }
    public void setPerfilRiesgo(String v) { this.perfilRiesgo = v; }
    public String getImagen() { return imagen; }
    public void setImagen(String v) { this.imagen = v; }
    public BigDecimal getValorUnidad() { return valorUnidad; }
    public void setValorUnidad(BigDecimal v) { this.valorUnidad = v; }
    public BigDecimal getValorUnidad30() { return valorUnidad30; }
    public void setValorUnidad30(BigDecimal v) { this.valorUnidad30 = v; }
    public BigDecimal getValorUnidad365() { return valorUnidad365; }
    public void setValorUnidad365(BigDecimal v) { this.valorUnidad365 = v; }
    public BigDecimal getUnidades() { return unidades; }
    public void setUnidades(BigDecimal v) { this.unidades = v; }
    public Boolean getAdvertenciaAceptada() { return advertenciaAceptada; }
    public void setAdvertenciaAceptada(Boolean v) { this.advertenciaAceptada = v; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente v) { this.cliente = v; }
}
