package co.edu.unicauca.reportesplusAPI.posgrados.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO que representa la respuesta completa de movimientos con información del posgrado")
public class MovimientosPosgradoResponseDto {

    @Schema(description = "Nombre del posgrado")
    private String nombrePosgrado;

    @Schema(description = "Fecha de inicio del período")
    private LocalDate fechaInicio;

    @Schema(description = "Fecha de fin del período")
    private LocalDate fechaFin;

    @Schema(description = "Lista de movimientos presupuestales")
    private List<MovimientoResponseDto> movimientos;

    @Schema(description = "Lista de movimientos presupuestales")
    private List<MovimientoResponseDto> movimientosIngresos;

    @Schema(description = "Lista de movimientos presupuestales")
    private List<MovimientoResponseDto> movimientosEgresos;

    @Schema(description = "Lista de movimientos presupuestales")
    private List<MovimientoResponseDto> movimientosDescuentos;
}