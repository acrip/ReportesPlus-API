package co.edu.unicauca.reportesplusAPI.movimientos.ingresos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IngresoModel {
    private String modetido;
    private String modenume;
    private LocalDate modefech;
    private String modecumo;
    private String modeterc;
    private String modenomb;
    private String modeobse;
    private int modevalo;
}