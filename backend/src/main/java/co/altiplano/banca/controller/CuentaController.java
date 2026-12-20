package co.altiplano.banca.controller;

import co.altiplano.banca.dto.CuentaDTO;
import co.altiplano.banca.service.CuentaService;
import co.altiplano.banca.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {
    private final CuentaService service;
    private final PdfService pdf;

    public CuentaController(CuentaService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<CuentaDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public CuentaDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Cuenta", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CuentaDTO create(@RequestBody CuentaDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public CuentaDTO update(@PathVariable Long id, @RequestBody CuentaDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
