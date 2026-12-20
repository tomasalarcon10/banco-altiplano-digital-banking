package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CompraDTO {
    private Long id;
    private Long version;
    private String comercio;
    private String categoria;
    private String ciudad;
    private LocalDateTime fecha;
    private BigDecimal valor;
    private Integer cuotas;
    private Boolean internacional;
    private BigDecimal tasaEa;
    private Long tarjetaId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getTarjetaId() { return tarjetaId; }
    public void setTarjetaId(Long v) { this.tarjetaId = v; }
}
