package co.altiplano.banca.controller;

import co.altiplano.banca.dto.ParticipacionFondoDTO;
import co.altiplano.banca.service.ParticipacionFondoService;
import co.altiplano.banca.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/participaciones-fondos")
public class ParticipacionFondoController {
    private final ParticipacionFondoService service;
    private final PdfService pdf;

    public ParticipacionFondoController(ParticipacionFondoService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<ParticipacionFondoDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public ParticipacionFondoDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Participación en fondo", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ParticipacionFondoDTO create(@RequestBody ParticipacionFondoDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public ParticipacionFondoDTO update(@PathVariable Long id, @RequestBody ParticipacionFondoDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
