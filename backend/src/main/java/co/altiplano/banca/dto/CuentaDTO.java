package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CuentaDTO {
    private Long id;
    private Long version;
    private String numero;
    private String tipo;
    private LocalDate fechaApertura;
    private BigDecimal saldoDisponible;
    private BigDecimal saldoCanje;
    private Boolean exentaGmf;
    private String estado;
    private Long clienteId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNumero() { return numero; }
    public void setNumero(String v) { this.numero = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public LocalDate getFechaApertura() { return fechaApertura; }
    public void setFechaApertura(LocalDate v) { this.fechaApertura = v; }
    public BigDecimal getSaldoDisponible() { return saldoDisponible; }
    public void setSaldoDisponible(BigDecimal v) { this.saldoDisponible = v; }
    public BigDecimal getSaldoCanje() { return saldoCanje; }
    public void setSaldoCanje(BigDecimal v) { this.saldoCanje = v; }
    public Boolean getExentaGmf() { return exentaGmf; }
    public void setExentaGmf(Boolean v) { this.exentaGmf = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long v) { this.clienteId = v; }
}
