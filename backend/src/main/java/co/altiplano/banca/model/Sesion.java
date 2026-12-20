package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Sesion extends BaseEntity {
    private LocalDateTime inicio;
    private LocalDateTime fin;
    private String ip;
    private String ciudad;
    private String resultado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dispositivo_id")
    private Dispositivo dispositivo;

    public LocalDateTime getInicio() { return inicio; }
    public void setInicio(LocalDateTime v) { this.inicio = v; }
    public LocalDateTime getFin() { return fin; }
    public void setFin(LocalDateTime v) { this.fin = v; }
    public String getIp() { return ip; }
    public void setIp(String v) { this.ip = v; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String v) { this.ciudad = v; }
    public String getResultado() { return resultado; }
    public void setResultado(String v) { this.resultado = v; }
    public Dispositivo getDispositivo() { return dispositivo; }
    public void setDispositivo(Dispositivo v) { this.dispositivo = v; }
}
