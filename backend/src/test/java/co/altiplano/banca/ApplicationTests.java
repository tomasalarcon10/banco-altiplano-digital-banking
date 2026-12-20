package co.altiplano.banca;

import co.altiplano.banca.dto.*;
import co.altiplano.banca.exception.BusinessException;
import co.altiplano.banca.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ApplicationTests {
    @Autowired MockMvc mvc;
    @Autowired ClienteService clienteService;
    @Autowired DispositivoService dispositivoService;
    @Autowired SesionService sesionService;
    @Autowired CuentaService cuentaService;
    @Autowired BolsilloService bolsilloService;
    @Autowired MovimientoService movimientoService;
    @Autowired TransferenciaService transferenciaService;
    @Autowired ComprobanteService comprobanteService;
    @Autowired LlaveBreBService llaveBreBService;
    @Autowired DestinatarioService destinatarioService;
    @Autowired PagoFacturaService pagoFacturaService;
    @Autowired RecargaService recargaService;
    @Autowired TarjetaService tarjetaService;
    @Autowired CompraService compraService;
    @Autowired CuotaCompraService cuotaCompraService;
    @Autowired CreditoService creditoService;
    @Autowired CuotaCreditoService cuotaCreditoService;
    @Autowired PagoCuotaService pagoCuotaService;
    @Autowired ParticipacionFondoService participacionFondoService;
    @Autowired MovimientoFondoService movimientoFondoService;
    @Autowired CdtService cdtService;
    @Autowired CertificadoService certificadoService;
    @Autowired SolicitudService solicitudService;
    @Autowired NotaSeguimientoService notaSeguimientoService;

    @Test
    void everyResourceListsReportsAndCalculates() throws Exception {
        mvc.perform(get("/api/clientes")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/clientes/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/clientes/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/dispositivos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/dispositivos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/dispositivos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/sesiones")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/sesiones/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/sesiones/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/cuentas")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/cuentas/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/cuentas/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/bolsillos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/bolsillos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/bolsillos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/movimientos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/movimientos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/movimientos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/transferencias")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/transferencias/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/transferencias/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/comprobantes")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/comprobantes/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/comprobantes/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/llaves-breb")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/llaves-breb/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/llaves-breb/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/destinatarios")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/destinatarios/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/destinatarios/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/pagos-facturas")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/pagos-facturas/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/pagos-facturas/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/recargas")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/recargas/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/recargas/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/tarjetas")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/tarjetas/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/tarjetas/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/compras")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/compras/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/compras/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/cuotas-compras")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/cuotas-compras/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/cuotas-compras/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/creditos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/creditos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/creditos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/cuotas-creditos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/cuotas-creditos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/cuotas-creditos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/pagos-cuotas")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/pagos-cuotas/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/pagos-cuotas/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/participaciones-fondos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/participaciones-fondos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/participaciones-fondos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/movimientos-fondos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/movimientos-fondos/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/movimientos-fondos/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/cdts")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/cdts/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/cdts/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/certificados")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/certificados/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/certificados/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/solicitudes")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/solicitudes/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/solicitudes/1/calc")).andExpect(status().isOk());
        mvc.perform(get("/api/notas-seguimiento")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
        mvc.perform(get("/api/notas-seguimiento/1/pdf")).andExpect(status().isOk());
        mvc.perform(get("/api/notas-seguimiento/1/calc")).andExpect(status().isOk());
    }

    @Test
    void enumeratedValuesAreValidated() {
        assertThrows(BusinessException.class, () -> {
            ClienteDTO d = clienteService.findById(1L);
            d.setTipoDocumento("valor-invalido");
            clienteService.update(1L, d);
        });
    }

    @Test
    void staleVersionIsRejected() {
        ClienteDTO d = clienteService.findById(1L);
        d.setVersion(99L);
        assertThrows(RuntimeException.class, () -> clienteService.update(1L, d));
    }

    @Test
    void b1ThreeWrongPasswordsBlockTheClient() {
        for (int i = 0; i < 3; i++) {
            SesionDTO s = new SesionDTO();
            s.setDispositivoId(1L);
            s.setInicio(LocalDateTime.now().plusMinutes(i));
            s.setIp("10.0.0.1");
            s.setCiudad("Bogotá");
            s.setResultado("clave errada");
            sesionService.create(s);
        }
        assertEquals("bloqueado", clienteService.findById(1L).getEstado());
    }

    @Test
    void b4SeizedAccountCannotDebit() {
        CuentaDTO c = cuentaService.findById(1L);
        c.setEstado("embargada");
        cuentaService.update(1L, c);
        MovimientoDTO m = new MovimientoDTO();
        m.setCuentaId(1L);
        m.setTipo("débito");
        m.setCanal("app");
        m.setValor(new BigDecimal("10000"));
        m.setFecha(LocalDateTime.now());
        m.setDescripcion("Prueba");
        assertEquals("B4", assertThrows(BusinessException.class, () -> movimientoService.create(m)).getCodigo());
    }

    @Test
    void b5DailyLimitIsEnforced() {
        ClienteDTO cl = clienteService.findById(1L);
        TransferenciaDTO t = new TransferenciaDTO();
        t.setClienteId(1L);
        t.setOrigen("X");
        t.setDestino("Y");
        t.setTipo("a otros bancos");
        t.setFrecuencia("única");
        t.setEstado("programada");
        t.setFechaProgramada(LocalDate.now());
        t.setDescripcion("Prueba");
        t.setValor(cl.getLimiteDiario().add(BigDecimal.ONE));
        assertEquals("B5", assertThrows(BusinessException.class, () -> transferenciaService.create(t)).getCodigo());
    }

    @Test
    void b9RateAboveUsuryIsRejected() {
        CompraDTO c = new CompraDTO();
        c.setTarjetaId(1L);
        c.setComercio("Tienda");
        c.setCategoria("mercado");
        c.setCiudad("Bogotá");
        c.setFecha(LocalDateTime.now());
        c.setValor(new BigDecimal("1000"));
        c.setCuotas(1);
        c.setInternacional(false);
        c.setTasaEa(new BigDecimal("0.35"));
        assertEquals("B9", assertThrows(BusinessException.class, () -> compraService.create(c)).getCodigo());
    }

    @Test
    void b10InstallmentAbove40PercentOfIncome() {
        CreditoDTO c = new CreditoDTO();
        c.setClienteId(1L);
        c.setTipo("libre inversión");
        c.setMonto(new BigDecimal("900000000"));
        c.setPlazoMeses(12);
        c.setTasaEa(new BigDecimal("0.20"));
        c.setFechaDesembolso(LocalDate.now());
        c.setEstado("aprobado");
        assertEquals("B10", assertThrows(BusinessException.class, () -> creditoService.create(c)).getCodigo());
    }

    @Test
    void b11ClientInArrearsCannotApply() {
        CuotaCreditoDTO q = new CuotaCreditoDTO();
        q.setCreditoId(1L);
        q.setNumero(99);
        q.setFecha(LocalDate.now().minusDays(45));
        q.setCapital(new BigDecimal("100000"));
        q.setInteres(new BigDecimal("1000"));
        q.setSeguro(new BigDecimal("500"));
        q.setSaldoDespues(BigDecimal.ZERO);
        q.setEstado("vencida");
        cuotaCreditoService.create(q);
        CreditoDTO c = new CreditoDTO();
        c.setClienteId(1L);
        c.setTipo("libranza");
        c.setMonto(new BigDecimal("1000000"));
        c.setPlazoMeses(12);
        c.setTasaEa(new BigDecimal("0.15"));
        c.setFechaDesembolso(LocalDate.now());
        c.setEstado("en estudio");
        assertEquals("B11", assertThrows(BusinessException.class, () -> creditoService.create(c)).getCodigo());
    }

    @Test
    void b14ConservativeClientNeedsWarning() {
        ParticipacionFondoDTO p = new ParticipacionFondoDTO();
        p.setClienteId(1L);
        p.setFondo("Acciones");
        p.setPerfilRiesgo("agresivo");
        p.setImagen("/img/participacionFondo-1.svg");
        p.setValorUnidad(new BigDecimal("10000"));
        p.setUnidades(new BigDecimal("10"));
        p.setAdvertenciaAceptada(false);
        assertEquals("B14", assertThrows(BusinessException.class, () -> participacionFondoService.create(p)).getCodigo());
        p.setAdvertenciaAceptada(true);
        assertNotNull(participacionFondoService.create(p).getId());
    }

    @Test
    void b15ClaimCannotCloseWithoutAnswer() {
        SolicitudDTO s = solicitudService.findById(1L);
        s.setEstado("cerrada");
        s.setRespuesta("");
        assertEquals("B15", assertThrows(BusinessException.class, () -> solicitudService.update(1L, s)).getCodigo());
    }
}
