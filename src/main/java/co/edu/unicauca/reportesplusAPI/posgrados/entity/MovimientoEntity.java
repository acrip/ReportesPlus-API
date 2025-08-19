package co.edu.unicauca.reportesplusAPI.posgrados.entity;

import lombok.*;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoEntity {

    private String tipoDocumento;
    private Integer idMovimiento;
    private LocalDate fechaMovimiento;
    private String cuentaMovimiento;
    private String observacion;
    private Integer idTercero;
    private String tercero;
    private BigDecimal valorMovimiento;

}