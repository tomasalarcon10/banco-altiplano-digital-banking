package co.altiplano.banca.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class PagoCuota extends BaseEntity {
    private LocalDate fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal valor;
    private String canal;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cuota_credito_id")
    private CuotaCredito cuotaCredito;

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public String getCanal() { return canal; }
    public void setCanal(String v) { this.canal = v; }
    public CuotaCredito getCuotaCredito() { return cuotaCredito; }
    public void setCuotaCredito(CuotaCredito v) { this.cuotaCredito = v; }
}
