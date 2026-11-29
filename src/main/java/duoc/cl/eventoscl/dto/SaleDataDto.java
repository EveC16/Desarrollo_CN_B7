package duoc.cl.eventoscl.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleDataDto {

    private Long eventoId;
    private String nombreEvento;
    private LocalDateTime fechaHora;  
    private Long entradasVendidas;  
    private BigDecimal totalVentas;

}
