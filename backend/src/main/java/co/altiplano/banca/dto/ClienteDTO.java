package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ClienteDTO {
    private Long id;
    private Long version;
    private String nombre;
    private String tipoDocumento;
    private String numeroDocumento;
    private String foto;
    private LocalDate fechaNacimiento;
    private String celular;
    private String correo;
    private String direccion;
    private String segmento;
    private String estado;
    private BigDecimal ingresosMensuales;
    private BigDecimal limiteDiario;
    private String perfilRiesgo;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String v) { this.tipoDocumento = v; }
    public String getNumeroDocumento() { return numeroDocumento; }
    public void setNumeroDocumento(String v) { this.numeroDocumento = v; }
    public String getFoto() { return foto; }
    public void setFoto(String v) { this.foto = v; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate v) { this.fechaNacimiento = v; }
    public String getCelular() { return celular; }
    public void setCelular(String v) { this.celular = v; }
    public String getCorreo() { return correo; }
    public void setCorreo(String v) { this.correo = v; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String v) { this.direccion = v; }
    public String getSegmento() { return segmento; }
    public void setSegmento(String v) { this.segmento = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public BigDecimal getIngresosMensuales() { return ingresosMensuales; }
    public void setIngresosMensuales(BigDecimal v) { this.ingresosMensuales = v; }
    public BigDecimal getLimiteDiario() { return limiteDiario; }
    public void setLimiteDiario(BigDecimal v) { this.limiteDiario = v; }
    public String getPerfilRiesgo() { return perfilRiesgo; }
    public void setPerfilRiesgo(String v) { this.perfilRiesgo = v; }
}
