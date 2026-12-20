package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class BolsilloDTO {
    private Long id;
    private Long version;
    private String nombre;
    private String icono;
    private BigDecimal meta;
    private LocalDate fechaMeta;
    private BigDecimal saldo;
    private Long cuentaId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getIcono() { return icono; }
    public void setIcono(String v) { this.icono = v; }
    public BigDecimal getMeta() { return meta; }
    public void setMeta(BigDecimal v) { this.meta = v; }
    public LocalDate getFechaMeta() { return fechaMeta; }
    public void setFechaMeta(LocalDate v) { this.fechaMeta = v; }
    public BigDecimal getSaldo() { return saldo; }
    public void setSaldo(BigDecimal v) { this.saldo = v; }
    public Long getCuentaId() { return cuentaId; }
    public void setCuentaId(Long v) { this.cuentaId = v; }
}
