package co.altiplano.banca.controller;

import co.altiplano.banca.dto.PagoFacturaDTO;
import co.altiplano.banca.service.PagoFacturaService;
import co.altiplano.banca.service.PdfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pagos-facturas")
public class PagoFacturaController {
    private final PagoFacturaService service;
    private final PdfService pdf;

    public PagoFacturaController(PagoFacturaService service, PdfService pdf) {
        this.service = service;
        this.pdf = pdf;
    }

    @GetMapping
    public List<PagoFacturaDTO> list(@RequestParam(required = false) Long parentId) {
        return parentId == null ? service.findAll() : service.findByParent(parentId);
    }

    @GetMapping("/{id}")
    public PagoFacturaDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/calc")
    public Map<String, Object> calc(@PathVariable Long id) {
        return service.calc(id);
    }

    @GetMapping(value = "/{id}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] pdf(@PathVariable Long id) {
        return pdf.ficha("Pago de factura", service.ficha(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PagoFacturaDTO create(@RequestBody PagoFacturaDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public PagoFacturaDTO update(@PathVariable Long id, @RequestBody PagoFacturaDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
