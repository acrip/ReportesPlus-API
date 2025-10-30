package co.edu.unicauca.reportesplusAPI.movimientos.descuentos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DescuentoResponseDTO {
    @JsonProperty("tipodcto")
    private String modetido;
    @JsonProperty("numero")
    private String modenume;
    @JsonProperty("fecha")
    private LocalDate modefech;
    @JsonProperty("cuenta")
    private String modecumo;
    @JsonProperty("tercero")
    private String modeterc;
    @JsonProperty("nombre")
    private String modenomb;
    @JsonProperty("observacion")
    private String modeobse;
    @JsonProperty("valor")
    private int modevalo;
}