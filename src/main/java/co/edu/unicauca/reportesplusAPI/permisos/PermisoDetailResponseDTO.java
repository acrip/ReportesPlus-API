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
class PermisoDetailResponseDTO {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("idUsuario")
    private String idUsuario;

    @JsonProperty("nombreUsuario")
    private String nombreUsuario;

    @JsonProperty("correoUsuario")
    private String correoUsuario;

    @JsonProperty("idDestino")
    private String idDestino;

    @JsonProperty("descripcionDestino")
    private String descripcionDestino;

    @JsonProperty("tipoDestino")
    private String tipoDestino;
}