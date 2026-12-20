package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ComprobanteDTO {
    private Long id;
    private Long version;
    private String numero;
    private String codigoQr;
    private LocalDateTime fecha;
    private Long transferenciaId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNumero() { return numero; }
    public void setNumero(String v) { this.numero = v; }
    public String getCodigoQr() { return codigoQr; }
    public void setCodigoQr(String v) { this.codigoQr = v; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime v) { this.fecha = v; }
    public Long getTransferenciaId() { return transferenciaId; }
    public void setTransferenciaId(Long v) { this.transferenciaId = v; }
}
