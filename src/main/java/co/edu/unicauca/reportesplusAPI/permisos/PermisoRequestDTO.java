package co.edu.unicauca.reportesplusAPI.permisos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermisoRequestDTO {

    @NotBlank(message = "El ID de usuario es obligatorio")
    @Size(max = 100, message = "El ID de usuario no puede exceder 100 caracteres")
    @JsonProperty("idUsuario")
    private String idUsuario;

    @NotBlank(message = "El ID de destino es obligatorio")
    @Size(max = 50, message = "El ID de destino no puede exceder 50 caracteres")
    @JsonProperty("idDestino")
    private String idDestino;
}