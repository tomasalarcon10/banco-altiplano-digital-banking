package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PagoCuotaDTO {
    private Long id;
    private Long version;
    private LocalDate fecha;
    private BigDecimal valor;
    private String canal;
    private Long cuotaCreditoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public String getCanal() { return canal; }
    public void setCanal(String v) { this.canal = v; }
    public Long getCuotaCreditoId() { return cuotaCreditoId; }
    public void setCuotaCreditoId(Long v) { this.cuotaCreditoId = v; }
}
