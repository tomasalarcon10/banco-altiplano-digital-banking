package co.altiplano.banca.controller;

import co.altiplano.banca.dto.CreditoDTO;
import co.altiplano.banca.service.CreditoService;
import co.altiplano.banca.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/creditos")
public class CreditoController {
    private final CreditoService service;
    private final PdfService pdf;

    public CreditoController(CreditoService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<CreditoDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public CreditoDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Crédito", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreditoDTO create(@RequestBody CreditoDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public CreditoDTO update(@PathVariable Long id, @RequestBody CreditoDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
