package co.altiplano.banca.service;

import co.altiplano.banca.exception.BusinessException;
import co.altiplano.banca.model.*;
import co.altiplano.banca.repository.*;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

/** Business rules B1..Bn (see docs/business-rules.md) and calculated values of every entity. */
@Component
public class BusinessRules {
    static final BigDecimal CERO = BigDecimal.ZERO;
    private final ClienteRepository clienteRepo;
    private final DispositivoRepository dispositivoRepo;
    private final SesionRepository sesionRepo;
    private final CuentaRepository cuentaRepo;
    private final BolsilloRepository bolsilloRepo;
    private final MovimientoRepository movimientoRepo;
    private final TransferenciaRepository transferenciaRepo;
    private final ComprobanteRepository comprobanteRepo;
    private final LlaveBreBRepository llaveBreBRepo;
    private final DestinatarioRepository destinatarioRepo;
    private final PagoFacturaRepository pagoFacturaRepo;
    private final RecargaRepository recargaRepo;
    private final TarjetaRepository tarjetaRepo;
    private final CompraRepository compraRepo;
    private final CuotaCompraRepository cuotaCompraRepo;
    private final CreditoRepository creditoRepo;
    private final CuotaCreditoRepository cuotaCreditoRepo;
    private final PagoCuotaRepository pagoCuotaRepo;
    private final ParticipacionFondoRepository participacionFondoRepo;
    private final MovimientoFondoRepository movimientoFondoRepo;
    private final CdtRepository cdtRepo;
    private final CertificadoRepository certificadoRepo;
    private final SolicitudRepository solicitudRepo;
    private final NotaSeguimientoRepository notaSeguimientoRepo;
    private final ExternalServices ext;

    public BusinessRules(ClienteRepository clienteRepo, DispositivoRepository dispositivoRepo, SesionRepository sesionRepo, CuentaRepository cuentaRepo, BolsilloRepository bolsilloRepo, MovimientoRepository movimientoRepo, TransferenciaRepository transferenciaRepo, ComprobanteRepository comprobanteRepo, LlaveBreBRepository llaveBreBRepo, DestinatarioRepository destinatarioRepo, PagoFacturaRepository pagoFacturaRepo, RecargaRepository recargaRepo, TarjetaRepository tarjetaRepo, CompraRepository compraRepo, CuotaCompraRepository cuotaCompraRepo, CreditoRepository creditoRepo, CuotaCreditoRepository cuotaCreditoRepo, PagoCuotaRepository pagoCuotaRepo, ParticipacionFondoRepository participacionFondoRepo, MovimientoFondoRepository movimientoFondoRepo, CdtRepository cdtRepo, CertificadoRepository certificadoRepo, SolicitudRepository solicitudRepo, NotaSeguimientoRepository notaSeguimientoRepo, ExternalServices ext) {
        this.clienteRepo = clienteRepo;
        this.dispositivoRepo = dispositivoRepo;
        this.sesionRepo = sesionRepo;
        this.cuentaRepo = cuentaRepo;
        this.bolsilloRepo = bolsilloRepo;
        this.movimientoRepo = movimientoRepo;
        this.transferenciaRepo = transferenciaRepo;
        this.comprobanteRepo = comprobanteRepo;
        this.llaveBreBRepo = llaveBreBRepo;
        this.destinatarioRepo = destinatarioRepo;
        this.pagoFacturaRepo = pagoFacturaRepo;
        this.recargaRepo = recargaRepo;
        this.tarjetaRepo = tarjetaRepo;
        this.compraRepo = compraRepo;
        this.cuotaCompraRepo = cuotaCompraRepo;
        this.creditoRepo = creditoRepo;
        this.cuotaCreditoRepo = cuotaCreditoRepo;
        this.pagoCuotaRepo = pagoCuotaRepo;
        this.participacionFondoRepo = participacionFondoRepo;
        this.movimientoFondoRepo = movimientoFondoRepo;
        this.cdtRepo = cdtRepo;
        this.certificadoRepo = certificadoRepo;
        this.solicitudRepo = solicitudRepo;
        this.notaSeguimientoRepo = notaSeguimientoRepo;
        this.ext = ext;
    }

    static BigDecimal nz(BigDecimal v) { return v == null ? CERO : v; }
    static BigDecimal pct(BigDecimal a, BigDecimal b) { return b == null || b.signum() == 0 ? CERO : nz(a).multiply(BigDecimal.valueOf(100)).divide(b, 2, RoundingMode.HALF_UP); }
    static void regla(boolean violada, String codigo) { if (violada) throw new BusinessException(codigo); }
    static final BigDecimal TASA_USURA = new BigDecimal("0.2600"); // certified monthly by the Superfinanciera; configurable

    static BigDecimal cuotaFija(BigDecimal monto, BigDecimal tasaEa, Integer meses) {
        if (monto == null || tasaEa == null || meses == null || meses <= 0) return CERO;
        double i = Math.pow(1 + tasaEa.doubleValue(), 1.0 / 12) - 1; // monthly rate from the effective annual rate
        double c = i == 0 ? monto.doubleValue() / meses : monto.doubleValue() * i / (1 - Math.pow(1 + i, -meses));
        return BigDecimal.valueOf(c).setScale(0, RoundingMode.HALF_UP);
    }

    static long diasHabiles(LocalDate desde, LocalDate hasta) {
        long n = 0;
        for (LocalDate d = desde.plusDays(1); !d.isAfter(hasta); d = d.plusDays(1)) if (d.getDayOfWeek().getValue() <= 5) n++;
        return n;
    }

    public void onCliente(Cliente e, boolean nuevo) {

    }
    public void onDispositivo(Dispositivo e, boolean nuevo) {

    }
    public void onSesion(Sesion e, boolean nuevo) {
        // B1: Tres claves erradas seguidas bloquean al cliente hasta desbloqueo con clave dinámica.
        {
            Cliente c = e.getDispositivo().getCliente();
            regla("bloqueado".equals(c.getEstado()) && "exitosa".equals(e.getResultado()), "B1");
            if (nuevo && "clave errada".equals(e.getResultado())) {
                List<Sesion> previas = new ArrayList<>();
                for (Dispositivo d : dispositivoRepo.findByClienteId(c.getId())) previas.addAll(sesionRepo.findByDispositivoId(d.getId()));
                previas.sort(Comparator.comparing(Sesion::getInicio, Comparator.nullsFirst(Comparator.<LocalDateTime>naturalOrder())).reversed());
                long seguidas = previas.stream().limit(2).filter(s -> "clave errada".equals(s.getResultado())).count();
                if (seguidas == 2) c.setEstado("bloqueado");
            }
        }
    }
    public void onCuenta(Cuenta e, boolean nuevo) {
        // B3: Solo una cuenta por cliente puede estar marcada como exenta de GMF.
        {
            if (Boolean.TRUE.equals(e.getExentaGmf()))
                regla(cuentaRepo.findByClienteId(e.getCliente().getId()).stream().anyMatch(c -> Boolean.TRUE.equals(c.getExentaGmf()) && !Objects.equals(c.getId(), e.getId())), "B3");
        }
    }
    public void onBolsillo(Bolsillo e, boolean nuevo) {

    }
    public void onMovimiento(Movimiento e, boolean nuevo) {
        // B4: Una cuenta embargada o inactiva no puede originar débitos.
        {
            Cuenta c = e.getCuenta();
            boolean debito = "débito".equals(e.getTipo());
            regla(debito && ("embargada".equals(c.getEstado()) || "inactiva".equals(c.getEstado())), "B4");
            if (nuevo) {
                if (debito) regla(nz(c.getSaldoDisponible()).compareTo(nz(e.getValor())) < 0, "SALDO");
                c.setSaldoDisponible(debito ? nz(c.getSaldoDisponible()).subtract(nz(e.getValor())) : nz(c.getSaldoDisponible()).add(nz(e.getValor())));
                e.setSaldoResultante(c.getSaldoDisponible());
            }
        }
    }
    public void onTransferencia(Transferencia e, boolean nuevo) {
        // B2: Un dispositivo nuevo no puede transferir más de 500.000 COP en sus primeras 24 horas.
        {
            boolean dispositivoNuevo = dispositivoRepo.findByClienteId(e.getCliente().getId()).stream()
                .anyMatch(d -> d.getFechaInscripcion() != null && d.getFechaInscripcion().isAfter(LocalDateTime.now().minusHours(24)));
            regla(nuevo && dispositivoNuevo && nz(e.getValor()).compareTo(new BigDecimal("500000")) > 0, "B2");
        }
        // B5: Ninguna operación puede superar el límite diario configurado ni el saldo disponible.
        {
            if (nuevo) {
                Cliente c = e.getCliente();
                LocalDate hoy = LocalDate.now();
                BigDecimal hoyTotal = transferenciaRepo.findByClienteId(c.getId()).stream()
                    .filter(t -> hoy.equals(t.getFechaProgramada()) && !"rechazada".equals(t.getEstado()))
                    .map(t -> nz(t.getValor())).reduce(CERO, BigDecimal::add);
                regla(hoyTotal.add(nz(e.getValor())).compareTo(nz(c.getLimiteDiario())) > 0, "B5");
                Cuenta origen = cuentaRepo.findByClienteId(c.getId()).stream().filter(cu -> Objects.equals(cu.getNumero(), e.getOrigen())).findFirst().orElse(null);
                regla(origen != null && nz(origen.getSaldoDisponible()).compareTo(nz(e.getValor())) < 0, "B5");
            }
        }
        // B6: Un destinatario inscrito hace menos de 30 minutos no puede recibir más de 1.000.000 COP.
        {
            if (nuevo) {
                LocalDateTime hace30 = LocalDateTime.now().minusMinutes(30);
                boolean reciente = destinatarioRepo.findByClienteId(e.getCliente().getId()).stream()
                    .anyMatch(d -> Objects.equals(d.getNumeroCuenta(), e.getDestino()) && d.getFechaInscripcion() != null && d.getFechaInscripcion().isAfter(hace30));
                regla(reciente && nz(e.getValor()).compareTo(new BigDecimal("1000000")) > 0, "B6");
            }
        }
        // B7: Antes de enviar por llave se consulta el directorio Bre-B; una llave inexistente no puede recibir.
        {
            if (nuevo && "Bre-B".equals(e.getTipo())) regla(!Boolean.TRUE.equals(ext.directorioBreB(e.getDestino()).get("encontrada")), "B7");
        }
    }
    public void onComprobante(Comprobante e, boolean nuevo) {

    }
    public void onLlaveBreB(LlaveBreB e, boolean nuevo) {

    }
    public void onDestinatario(Destinatario e, boolean nuevo) {

    }
    public void onPagoFactura(PagoFactura e, boolean nuevo) {

    }
    public void onRecarga(Recarga e, boolean nuevo) {

    }
    public void onTarjeta(Tarjeta e, boolean nuevo) {

    }
    public void onCompra(Compra e, boolean nuevo) {
        // B8: Una tarjeta bloqueada no autoriza compras ni avances.
        {
            Tarjeta t = e.getTarjeta();
            regla(!"activa".equals(t.getEstado()), "B8");
            if (nuevo && "crédito".equals(t.getTipo())) {
                regla(nz(t.getCupoDisponible()).compareTo(nz(e.getValor())) < 0, "CUPO");
                t.setCupoDisponible(nz(t.getCupoDisponible()).subtract(nz(e.getValor())));
            }
        }
        // B9: La tasa de interés de ninguna compra puede superar la tasa de usura certificada por la Superfinanciera para el mes.
        {
            regla(nz(e.getTasaEa()).compareTo(TASA_USURA) > 0, "B9");
        }
    }
    public void onCuotaCompra(CuotaCompra e, boolean nuevo) {

    }
    public void onCredito(Credito e, boolean nuevo) {
        // B10: Un crédito no puede aprobarse si la cuota supera el 40 % de los ingresos declarados.
        {
            if ("aprobado".equals(e.getEstado())) {
                BigDecimal tope = nz(e.getCliente().getIngresosMensuales()).multiply(new BigDecimal("0.40"));
                regla(cuotaFija(e.getMonto(), e.getTasaEa(), e.getPlazoMeses()).compareTo(tope) > 0, "B10");
            }
        }
        // B11: Un cliente con un crédito en mora de más de 30 días no puede solicitar otro.
        {
            if (nuevo) {
                boolean mora30 = false;
                for (Credito c : creditoRepo.findByClienteId(e.getCliente().getId())) {
                    for (CuotaCredito q : cuotaCreditoRepo.findByCreditoId(c.getId())) {
                        if (!"pagada".equals(q.getEstado()) && q.getFecha() != null && q.getFecha().isBefore(LocalDate.now().minusDays(30))) mora30 = true;
                    }
                }
                regla(mora30, "B11");
            }
        }
        // B12: Antes de aprobar se consultan las centrales de riesgo; un puntaje menor a 550 no se aprueba.
        {
            if ("aprobado".equals(e.getEstado())) regla(((Number) ext.centralRiesgo(e.getCliente().getNumeroDocumento()).get("puntaje")).intValue() < 550, "B12");
        }
    }
    public void onCuotaCredito(CuotaCredito e, boolean nuevo) {

    }
    public void onPagoCuota(PagoCuota e, boolean nuevo) {

    }
    public void onParticipacionFondo(ParticipacionFondo e, boolean nuevo) {
        // B14: Un cliente con perfil conservador no puede invertir en un fondo agresivo sin aceptar una advertencia.
        {
            regla("conservador".equals(e.getCliente().getPerfilRiesgo()) && "agresivo".equals(e.getPerfilRiesgo()) && !Boolean.TRUE.equals(e.getAdvertenciaAceptada()), "B14");
        }
    }
    public void onMovimientoFondo(MovimientoFondo e, boolean nuevo) {

    }
    public void onCdt(Cdt e, boolean nuevo) {
        // B13: Un CDT no puede redimirse antes del vencimiento.
        {
            regla("redimido".equals(e.getEstado()) && e.getFechaVencimiento() != null && LocalDate.now().isBefore(e.getFechaVencimiento()), "B13");
        }
    }
    public void onCertificado(Certificado e, boolean nuevo) {

    }
    public void onSolicitud(Solicitud e, boolean nuevo) {
        // B15: Un reclamo no puede cerrarse sin respuesta registrada al cliente.
        {
            regla("reclamo".equals(e.getTipo()) && "cerrada".equals(e.getEstado()) && (e.getRespuesta() == null || e.getRespuesta().isBlank()), "B15");
        }
        // B16: Un reclamo sin respuesta en 15 días hábiles escala al defensor del consumidor financiero.
        {
            if ("reclamo".equals(e.getTipo()) && !"cerrada".equals(e.getEstado()) && e.getFecha() != null && diasHabiles(e.getFecha(), LocalDate.now()) > 15) e.setEstado("escalada");
        }
    }
    public void onNotaSeguimiento(NotaSeguimiento e, boolean nuevo) {

    }

    public Map<String, Object> calcCliente(Cliente e) {
        Map<String, Object> m = new LinkedHashMap<>();
        LocalDateTime hace24 = LocalDateTime.now().minusHours(24);
        long fallidos = 0;
        LocalDateTime ultimo = null;
        for (Dispositivo d : dispositivoRepo.findByClienteId(e.getId())) {
            for (Sesion s : sesionRepo.findByDispositivoId(d.getId())) {
                if ("clave errada".equals(s.getResultado()) && s.getInicio() != null && s.getInicio().isAfter(hace24)) fallidos++;
                if ("exitosa".equals(s.getResultado()) && s.getInicio() != null && (ultimo == null || s.getInicio().isAfter(ultimo))) ultimo = s.getInicio();
            }
        }
        BigDecimal total = CERO;
        for (Cuenta cu : cuentaRepo.findByClienteId(e.getId())) {
            total = total.add(nz(cu.getSaldoDisponible()));
            for (Bolsillo b : bolsilloRepo.findByCuentaId(cu.getId())) total = total.add(nz(b.getSaldo()));
        }
        m.put("Intentos fallidos (24 h)", fallidos);
        m.put("Último ingreso", ultimo == null ? "-" : ultimo.toString());
        m.put("Saldo total (cuentas + bolsillos)", total);
        return m;
    }
    public Map<String, Object> calcDispositivo(Dispositivo e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcSesion(Sesion e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcCuenta(Cuenta e) {
        Map<String, Object> m = new LinkedHashMap<>();
        YearMonth mes = YearMonth.now();
        BigDecimal debitos = movimientoRepo.findByCuentaId(e.getId()).stream()
            .filter(x -> "débito".equals(x.getTipo()) && x.getFecha() != null && YearMonth.from(x.getFecha()).equals(mes))
            .map(x -> nz(x.getValor())).reduce(CERO, BigDecimal::add);
        m.put("GMF cobrado en el mes", Boolean.TRUE.equals(e.getExentaGmf()) ? CERO : debitos.multiply(new BigDecimal("0.004")).setScale(0, RoundingMode.HALF_UP));
        m.put("Bolsillos", bolsilloRepo.findByCuentaId(e.getId()).size());
        return m;
    }
    public Map<String, Object> calcBolsillo(Bolsillo e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Avance hacia la meta (%)", pct(e.getSaldo(), e.getMeta()));
        return m;
    }
    public Map<String, Object> calcMovimiento(Movimiento e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcTransferencia(Transferencia e) {
        Map<String, Object> m = new LinkedHashMap<>();
        LocalDate hoy = LocalDate.now();
        BigDecimal hoyTotal = transferenciaRepo.findByClienteId(e.getCliente().getId()).stream()
            .filter(t -> hoy.equals(t.getFechaProgramada()) && !"rechazada".equals(t.getEstado()))
            .map(t -> nz(t.getValor())).reduce(CERO, BigDecimal::add);
        m.put("Transferido hoy", hoyTotal);
        m.put("Límite diario", nz(e.getCliente().getLimiteDiario()));
        m.put("Disponible hoy", nz(e.getCliente().getLimiteDiario()).subtract(hoyTotal).max(CERO));
        return m;
    }
    public Map<String, Object> calcComprobante(Comprobante e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcLlaveBreB(LlaveBreB e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcDestinatario(Destinatario e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcPagoFactura(PagoFactura e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Días para vencer", e.getFechaVencimiento() == null ? 0 : ChronoUnit.DAYS.between(LocalDate.now(), e.getFechaVencimiento()));
        return m;
    }
    public Map<String, Object> calcRecarga(Recarga e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcTarjeta(Tarjeta e) {
        Map<String, Object> m = new LinkedHashMap<>();
        BigDecimal usado = nz(e.getCupoTotal()).subtract(nz(e.getCupoDisponible()));
        LocalDate finMes = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
        BigDecimal minimo = CERO;
        for (Compra c : compraRepo.findByTarjetaId(e.getId())) {
            for (CuotaCompra q : cuotaCompraRepo.findByCompraId(c.getId())) {
                if ("pendiente".equals(q.getEstado()) && q.getFechaCobro() != null && !q.getFechaCobro().isAfter(finMes)) minimo = minimo.add(nz(q.getCapital())).add(nz(q.getInteres()));
            }
        }
        m.put("Cupo utilizado (%)", pct(usado, e.getCupoTotal()));
        m.put("Pago mínimo del periodo", minimo);
        m.put("Pago total", usado);
        return m;
    }
    public Map<String, Object> calcCompra(Compra e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Valor por cuota", e.getCuotas() == null || e.getCuotas() == 0 ? nz(e.getValor()) : nz(e.getValor()).divide(BigDecimal.valueOf(e.getCuotas()), 0, RoundingMode.HALF_UP));
        return m;
    }
    public Map<String, Object> calcCuotaCompra(CuotaCompra e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcCredito(Credito e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Cuota mensual", cuotaFija(e.getMonto(), e.getTasaEa(), e.getPlazoMeses()));
        long mora = 0;
        BigDecimal saldo = CERO;
        for (CuotaCredito q : cuotaCreditoRepo.findByCreditoId(e.getId())) {
            if (!"pagada".equals(q.getEstado())) {
                saldo = saldo.add(nz(q.getCapital()));
                if (q.getFecha() != null && q.getFecha().isBefore(LocalDate.now())) mora = Math.max(mora, ChronoUnit.DAYS.between(q.getFecha(), LocalDate.now()));
            }
        }
        m.put("Días de mora", mora);
        m.put("Saldo para cancelación total", saldo);
        return m;
    }
    public Map<String, Object> calcCuotaCredito(CuotaCredito e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcPagoCuota(PagoCuota e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcParticipacionFondo(ParticipacionFondo e) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("Saldo", nz(e.getUnidades()).multiply(nz(e.getValorUnidad())).setScale(0, RoundingMode.HALF_UP));
        m.put("Rentabilidad 30 días (%)", e.getValorUnidad30() == null ? CERO : pct(nz(e.getValorUnidad()).subtract(e.getValorUnidad30()), e.getValorUnidad30()));
        m.put("Rentabilidad 365 días (%)", e.getValorUnidad365() == null ? CERO : pct(nz(e.getValorUnidad()).subtract(e.getValorUnidad365()), e.getValorUnidad365()));
        return m;
    }
    public Map<String, Object> calcMovimientoFondo(MovimientoFondo e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcCdt(Cdt e) {
        Map<String, Object> m = new LinkedHashMap<>();
        LocalDate hasta = e.getFechaVencimiento() != null && e.getFechaVencimiento().isBefore(LocalDate.now()) ? e.getFechaVencimiento() : LocalDate.now();
        long dias = e.getFechaApertura() == null ? 0 : Math.max(0, ChronoUnit.DAYS.between(e.getFechaApertura(), hasta));
        double f = Math.pow(1 + nz(e.getTasaEa()).doubleValue(), dias / 365.0) - 1;
        m.put("Días transcurridos", dias);
        m.put("Intereses causados", nz(e.getMonto()).multiply(BigDecimal.valueOf(f)).setScale(0, RoundingMode.HALF_UP));
        return m;
    }
    public Map<String, Object> calcCertificado(Certificado e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
    public Map<String, Object> calcSolicitud(Solicitud e) {
        Map<String, Object> m = new LinkedHashMap<>();
        LocalDate fin = e.getFechaCierre() != null ? e.getFechaCierre() : LocalDate.now();
        m.put("Días hábiles", e.getFecha() == null ? 0 : diasHabiles(e.getFecha(), fin));
        double prom = solicitudRepo.findAll().stream().filter(s -> Objects.equals(s.getTipo(), e.getTipo()) && s.getFecha() != null && s.getFechaCierre() != null)
            .mapToLong(s -> diasHabiles(s.getFecha(), s.getFechaCierre())).average().orElse(0);
        m.put("Tiempo promedio de respuesta de su tipo (días hábiles)", BigDecimal.valueOf(prom).setScale(1, RoundingMode.HALF_UP));
        return m;
    }
    public Map<String, Object> calcNotaSeguimiento(NotaSeguimiento e) {
        Map<String, Object> m = new LinkedHashMap<>();

        return m;
    }
}
