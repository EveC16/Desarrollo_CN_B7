package duoc.cl.eventoscl.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import duoc.cl.eventoscl.dto.SaleDataDto;
import duoc.cl.eventoscl.repository.CompraRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReporteVentaService {

    private final CompraRepository compraRepository;

    @Transactional(readOnly = true)
    public List<SaleDataDto> obtenerReportePorEvento() {
        log.info("Generando reporte general de estadísticas de ventas por evento");
        return compraRepository.obtenerReportePorEvento();
    }

    @Transactional(readOnly = true)
    public SaleDataDto obtenerReportePorEventoId(Long eventoId) {
        if (eventoId == null || eventoId <= 0) {
            throw new IllegalArgumentException("El ID del evento debe ser mayor a cero");
        }
        log.info("Generando reporte de estadísticas para el evento ID: {}", eventoId);
        return compraRepository.obtenerReportePorEvento(eventoId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el evento con ID: " + eventoId));
    }

}
