package co.edu.unicauca.reportesplusAPI.posgrados.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioDestinoResponseDto {
    private Long id;
    private String usuario;
    private String idDestino;
}