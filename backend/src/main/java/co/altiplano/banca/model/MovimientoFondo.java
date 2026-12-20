package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class MovimientoFondo extends BaseEntity {
    private String tipo;
    private LocalDate fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal valor;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "participacion_fondo_id")
    private ParticipacionFondo participacionFondo;

    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public ParticipacionFondo getParticipacionFondo() { return participacionFondo; }
    public void setParticipacionFondo(ParticipacionFondo v) { this.participacionFondo = v; }
}
