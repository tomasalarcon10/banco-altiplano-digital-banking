package co.altiplano.banca.controller;

import co.altiplano.banca.dto.PagoCuotaDTO;
import co.altiplano.banca.service.PagoCuotaService;
import co.altiplano.banca.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pagos-cuotas")
public class PagoCuotaController {
    private final PagoCuotaService service;
    private final PdfService pdf;

    public PagoCuotaController(PagoCuotaService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<PagoCuotaDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public PagoCuotaDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Pago de cuota", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PagoCuotaDTO create(@RequestBody PagoCuotaDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public PagoCuotaDTO update(@PathVariable Long id, @RequestBody PagoCuotaDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
