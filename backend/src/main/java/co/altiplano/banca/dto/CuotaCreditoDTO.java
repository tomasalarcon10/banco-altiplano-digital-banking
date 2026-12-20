package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CuotaCreditoDTO {
    private Long id;
    private Long version;
    private Integer numero;
    private LocalDate fecha;
    private BigDecimal capital;
    private BigDecimal interes;
    private BigDecimal seguro;
    private BigDecimal saldoDespues;
    private String estado;
    private Long creditoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getCreditoId() { return creditoId; }
    public void setCreditoId(Long v) { this.creditoId = v; }
}
