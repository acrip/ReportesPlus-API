package co.edu.unicauca.reportesplusAPI.movimientos;

import co.edu.unicauca.reportesplusAPI.movimientos.descuentos.DescuentoModel;
import co.edu.unicauca.reportesplusAPI.movimientos.descuentos.DescuentoResponseDTO;
import co.edu.unicauca.reportesplusAPI.movimientos.ingresos.IngresoModel;
import co.edu.unicauca.reportesplusAPI.movimientos.ingresos.IngresoResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoResponseDTO {
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String codigoPosgrado;
    private String nombrePosgrado;
    private int totalIngresos;
    private int totalDescuentos;
    private List<IngresoResponseDTO> ingresos;
    private List<DescuentoResponseDTO> descuentos;

}