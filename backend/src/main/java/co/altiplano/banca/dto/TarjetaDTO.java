package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TarjetaDTO {
    private Long id;
    private Long version;
    private String franquicia;
    private String tipo;
    private String ultimos4;
    private String diseno;
    private LocalDate vencimiento;
    private BigDecimal cupoTotal;
    private BigDecimal cupoDisponible;
    private BigDecimal tasaEa;
    private String estado;
    private Long clienteId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getFranquicia() { return franquicia; }
    public void setFranquicia(String v) { this.franquicia = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getUltimos4() { return ultimos4; }
    public void setUltimos4(String v) { this.ultimos4 = v; }
    public String getDiseno() { return diseno; }
    public void setDiseno(String v) { this.diseno = v; }
    public LocalDate getVencimiento() { return vencimiento; }
    public void setVencimiento(LocalDate v) { this.vencimiento = v; }
    public BigDecimal getCupoTotal() { return cupoTotal; }
    public void setCupoTotal(BigDecimal v) { this.cupoTotal = v; }
    public BigDecimal getCupoDisponible() { return cupoDisponible; }
    public void setCupoDisponible(BigDecimal v) { this.cupoDisponible = v; }
    public BigDecimal getTasaEa() { return tasaEa; }
    public void setTasaEa(BigDecimal v) { this.tasaEa = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long v) { this.clienteId = v; }
}
