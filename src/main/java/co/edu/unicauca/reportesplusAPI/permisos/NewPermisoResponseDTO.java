package co.edu.unicauca.reportesplusAPI.permisos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewPermisoResponseDTO {
    @JsonProperty("correo")
    private String correo;

    @JsonProperty("posgradoId")
    private String idDestino;
}
