package co.altiplano.banca.controller;

import co.altiplano.banca.dto.NotaSeguimientoDTO;
import co.altiplano.banca.service.NotaSeguimientoService;
import co.altiplano.banca.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notas-seguimiento")
public class NotaSeguimientoController {
    private final NotaSeguimientoService service;
    private final PdfService pdf;

    public NotaSeguimientoController(NotaSeguimientoService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<NotaSeguimientoDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public NotaSeguimientoDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Nota de seguimiento", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotaSeguimientoDTO create(@RequestBody NotaSeguimientoDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public NotaSeguimientoDTO update(@PathVariable Long id, @RequestBody NotaSeguimientoDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
