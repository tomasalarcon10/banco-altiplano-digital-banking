package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class MovimientoDTO {
    private Long id;
    private Long version;
    private LocalDateTime fecha;
    private String descripcion;
    private String tipo;
    private String canal;
    private BigDecimal valor;
    private BigDecimal saldoResultante;
    private String referencia;
    private Long cuentaId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime v) { this.fecha = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getCanal() { return canal; }
    public void setCanal(String v) { this.canal = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public BigDecimal getSaldoResultante() { return saldoResultante; }
    public void setSaldoResultante(BigDecimal v) { this.saldoResultante = v; }
    public String getReferencia() { return referencia; }
    public void setReferencia(String v) { this.referencia = v; }
    public Long getCuentaId() { return cuentaId; }
    public void setCuentaId(Long v) { this.cuentaId = v; }
}
