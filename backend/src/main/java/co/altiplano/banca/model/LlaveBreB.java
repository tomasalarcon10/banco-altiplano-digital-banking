package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class LlaveBreB extends BaseEntity {
    private String tipo;
    private String valor;
    private String cuentaAsociada;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getValor() { return valor; }
    public void setValor(String v) { this.valor = v; }
    public String getCuentaAsociada() { return cuentaAsociada; }
    public void setCuentaAsociada(String v) { this.cuentaAsociada = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente v) { this.cliente = v; }
}
