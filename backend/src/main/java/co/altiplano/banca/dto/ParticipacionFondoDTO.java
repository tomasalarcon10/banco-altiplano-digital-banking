package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ParticipacionFondoDTO {
    private Long id;
    private Long version;
    private String fondo;
    private String perfilRiesgo;
    private String imagen;
    private BigDecimal valorUnidad;
    private BigDecimal valorUnidad30;
    private BigDecimal valorUnidad365;
    private BigDecimal unidades;
    private Boolean advertenciaAceptada;
    private Long clienteId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long v) { this.clienteId = v; }
}
