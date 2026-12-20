package co.altiplano.banca.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class LlaveBreBDTO {
    private Long id;
    private Long version;
    private String tipo;
    private String valor;
    private String cuentaAsociada;
    private String estado;
    private Long clienteId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getValor() { return valor; }
    public void setValor(String v) { this.valor = v; }
    public String getCuentaAsociada() { return cuentaAsociada; }
    public void setCuentaAsociada(String v) { this.cuentaAsociada = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long v) { this.clienteId = v; }
}
