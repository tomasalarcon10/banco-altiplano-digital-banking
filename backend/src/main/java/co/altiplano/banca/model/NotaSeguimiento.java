package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class NotaSeguimiento extends BaseEntity {
    private LocalDateTime fecha;
    private String autor;
    @Column(length = 2000)
    private String nota;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "solicitud_id")
    private Solicitud solicitud;

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime v) { this.fecha = v; }
    public String getAutor() { return autor; }
    public void setAutor(String v) { this.autor = v; }
    public String getNota() { return nota; }
    public void setNota(String v) { this.nota = v; }
    public Solicitud getSolicitud() { return solicitud; }
    public void setSolicitud(Solicitud v) { this.solicitud = v; }
}
