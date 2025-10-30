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
public class PermisoResponseDTO {

//    @JsonProperty("id")
//    private Long id;
//
//    @JsonProperty("idUsuario")
//    private String idUsuario;

    @JsonProperty("idDestino")
    private String idDestino;

    @JsonProperty("destino")
    private String destino;

    @JsonProperty("correo")
    private String correo;

    @JsonProperty("rol")
    private String rol;
}