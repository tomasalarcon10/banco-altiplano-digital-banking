package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class MovimientoFondoDTO {
    private Long id;
    private Long version;
    private String tipo;
    private LocalDate fecha;
    private BigDecimal valor;
    private Long participacionFondoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public Long getParticipacionFondoId() { return participacionFondoId; }
    public void setParticipacionFondoId(Long v) { this.participacionFondoId = v; }
}
