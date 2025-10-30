package co.edu.unicauca.reportesplusAPI.movimientos.descuentos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DescuentoModel {
    private String modetido;
    private String modenume;
    private LocalDate modefech;
    private String modecumo;
    private String modeterc;
    private String modenomb;
    private String modeobse;
    private int modevalo;
}