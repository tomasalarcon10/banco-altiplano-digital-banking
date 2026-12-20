package co.altiplano.banca.service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** Simulated external services (deterministic, no network) so the project runs anywhere. */
@Service
public class ExternalServices {
    static int h(String s) { return Math.abs(s == null ? 0 : s.hashCode()); }

    /** Simulated: Bre-B key directory: masked holder name and destination bank */
    public Map<String, Object> directorioBreB(String llave) {
        Map<String, Object> r = new LinkedHashMap<>();
        boolean ok = llave != null && llave.length() >= 5 && !llave.startsWith("000");
        r.put("llave", llave);
        r.put("encontrada", ok);
        if (ok) {
            String[] nombres = {"Ca*** Re***", "An*** Ri***", "Va*** Os***", "Ju*** He***"};
            String[] bancos = {"Banco Altiplano", "Bancolombia", "Davivienda", "Nequi", "Banco de Bogotá"};
            r.put("titular", nombres[h(llave) % nombres.length]);
            r.put("entidad", bancos[h(llave) % bancos.length]);
        }
        return r;
    }
    /** Simulated: credit bureau: score and reported obligations */
    public Map<String, Object> centralRiesgo(String documento) {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("documento", documento);
        r.put("puntaje", 450 + h(documento) % 451);
        r.put("obligacionesReportadas", h(documento) % 6);
        r.put("saldoReportado", BigDecimal.valueOf((h(documento) % 90 + 5) * 1_000_000L));
        return r;
    }
}
