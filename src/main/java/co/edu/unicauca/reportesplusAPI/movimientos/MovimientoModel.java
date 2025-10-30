package co.edu.unicauca.reportesplusAPI.movimientos;

import co.edu.unicauca.reportesplusAPI.movimientos.descuentos.DescuentoModel;
import co.edu.unicauca.reportesplusAPI.movimientos.ingresos.IngresoModel;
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
public class MovimientoModel {
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String codigoPosgrado;
    private String nombrePosgrado;
    private List<IngresoModel> ingresos;
    private int totalIngresos;
    private List<DescuentoModel> descuentos;
    private int totalDescuentos;
}