package co.edu.unicauca.reportesplusAPI.posgrados.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO que representa un movimiento presupuestal")
public class MovimientoResponseDto {
    private String tipoDocumento;
    private Integer idMovimiento;
    private LocalDate fechaMovimiento;
    private String cuentaMovimiento;
    private String observacion;
    private BigDecimal idTercero;
    private String tercero;
    private BigDecimal valorMovimiento;
}

