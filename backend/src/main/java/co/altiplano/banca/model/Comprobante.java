package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Comprobante extends BaseEntity {
    private String numero;
    private String codigoQr;
    private LocalDateTime fecha;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transferencia_id")
    private Transferencia transferencia;

    public String getNumero() { return numero; }
    public void setNumero(String v) { this.numero = v; }
    public String getCodigoQr() { return codigoQr; }
    public void setCodigoQr(String v) { this.codigoQr = v; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime v) { this.fecha = v; }
    public Transferencia getTransferencia() { return transferencia; }
    public void setTransferencia(Transferencia v) { this.transferencia = v; }
}
