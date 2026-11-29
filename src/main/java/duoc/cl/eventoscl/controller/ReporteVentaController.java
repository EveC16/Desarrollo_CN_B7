package duoc.cl.eventoscl.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import duoc.cl.eventoscl.dto.SaleDataDto;
import duoc.cl.eventoscl.service.ReporteVentaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/reporte")
@RequiredArgsConstructor
public class ReporteVentaController {

    private final ReporteVentaService reporteVentaService;

    @GetMapping("/eventos")
    public ResponseEntity<List<SaleDataDto>> reportarEstadisticasGenerales() {
        List<SaleDataDto> estadisticas = reporteVentaService.obtenerReportePorEvento();
        return ResponseEntity.ok(estadisticas);
    }

    @GetMapping("/eventos/{eventoId}")
    public ResponseEntity<SaleDataDto> reportarPorEvento(@PathVariable Long eventoId) {
        SaleDataDto estadistica = reporteVentaService.obtenerReportePorEventoId(eventoId);
        return ResponseEntity.ok(estadistica);
    }

}
