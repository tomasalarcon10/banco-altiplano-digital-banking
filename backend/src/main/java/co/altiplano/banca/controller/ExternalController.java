package co.altiplano.banca.controller;

import co.altiplano.banca.service.ExternalServices;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/externo")
public class ExternalController {
    private final ExternalServices ext;

    public ExternalController(ExternalServices ext) {
        this.ext = ext;
    }

    @GetMapping("/breb/{llave}")
    public Map<String, Object> directorioBreB(@PathVariable String llave) {
        return ext.directorioBreB(llave);
    }
    @GetMapping("/centrales-riesgo/{documento}")
    public Map<String, Object> centralRiesgo(@PathVariable String documento) {
        return ext.centralRiesgo(documento);
    }
}
