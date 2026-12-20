package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CreditoDTO {
    private Long id;
    private Long version;
    private String tipo;
    private BigDecimal monto;
    private Integer plazoMeses;
    private BigDecimal tasaEa;
    private LocalDate fechaDesembolso;
    private String estado;
    private String soporte;
    private Boolean reducePlazo;
    private Long clienteId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal v) { this.monto = v; }
    public Integer getPlazoMeses() { return plazoMeses; }
    public void setPlazoMeses(Integer v) { this.plazoMeses = v; }
    public BigDecimal getTasaEa() { return tasaEa; }
    public void setTasaEa(BigDecimal v) { this.tasaEa = v; }
    public LocalDate getFechaDesembolso() { return fechaDesembolso; }
    public void setFechaDesembolso(LocalDate v) { this.fechaDesembolso = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public String getSoporte() { return soporte; }
    public void setSoporte(String v) { this.soporte = v; }
    public Boolean getReducePlazo() { return reducePlazo; }
    public void setReducePlazo(Boolean v) { this.reducePlazo = v; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long v) { this.clienteId = v; }
}
