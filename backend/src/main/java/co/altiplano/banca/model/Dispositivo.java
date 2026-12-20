package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Dispositivo extends BaseEntity {
    private String nombreEquipo;
    private String sistemaOperativo;
    private LocalDateTime fechaInscripcion;
    private LocalDateTime ultimaConexion;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public String getNombreEquipo() { return nombreEquipo; }
    public void setNombreEquipo(String v) { this.nombreEquipo = v; }
    public String getSistemaOperativo() { return sistemaOperativo; }
    public void setSistemaOperativo(String v) { this.sistemaOperativo = v; }
    public LocalDateTime getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(LocalDateTime v) { this.fechaInscripcion = v; }
    public LocalDateTime getUltimaConexion() { return ultimaConexion; }
    public void setUltimaConexion(LocalDateTime v) { this.ultimaConexion = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente v) { this.cliente = v; }
}
