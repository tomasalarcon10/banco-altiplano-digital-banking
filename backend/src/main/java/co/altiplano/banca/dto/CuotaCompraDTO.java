package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CuotaCompraDTO {
    private Long id;
    private Long version;
    private Integer numero;
    private BigDecimal capital;
    private BigDecimal interes;
    private LocalDate fechaCobro;
    private String estado;
    private Long compraId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getCompraId() { return compraId; }
    public void setCompraId(Long v) { this.compraId = v; }
}
