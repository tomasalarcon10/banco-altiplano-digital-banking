package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class NotaSeguimientoDTO {
    private Long id;
    private Long version;
    private LocalDateTime fecha;
    private String autor;
    private String nota;
    private Long solicitudId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime v) { this.fecha = v; }
    public String getAutor() { return autor; }
    public void setAutor(String v) { this.autor = v; }
    public String getNota() { return nota; }
    public void setNota(String v) { this.nota = v; }
    public Long getSolicitudId() { return solicitudId; }
    public void setSolicitudId(Long v) { this.solicitudId = v; }
}
