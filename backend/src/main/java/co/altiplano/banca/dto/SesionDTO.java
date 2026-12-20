package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SesionDTO {
    private Long id;
    private Long version;
    private LocalDateTime inicio;
    private LocalDateTime fin;
    private String ip;
    private String ciudad;
    private String resultado;
    private Long dispositivoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getDispositivoId() { return dispositivoId; }
    public void setDispositivoId(Long v) { this.dispositivoId = v; }
}
