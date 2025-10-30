package co.edu.unicauca.reportesplusAPI.destino;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DestinoResponseDTO {

    @JsonProperty("codigo")
    private String destCodi;

    @JsonProperty("descripcion")
    private String destDesc;

    // Corregir, no se necesita destipo sino destesta
    @JsonProperty("tipo")
    private String destTipo;
}