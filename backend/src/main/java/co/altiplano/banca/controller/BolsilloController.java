package co.altiplano.banca.controller;

import co.altiplano.banca.dto.BolsilloDTO;
import co.altiplano.banca.service.BolsilloService;
import co.altiplano.banca.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bolsillos")
public class BolsilloController {
    private final BolsilloService service;
    private final PdfService pdf;

    public BolsilloController(BolsilloService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<BolsilloDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public BolsilloDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Bolsillo", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BolsilloDTO create(@RequestBody BolsilloDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public BolsilloDTO update(@PathVariable Long id, @RequestBody BolsilloDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
