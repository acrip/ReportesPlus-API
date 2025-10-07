package co.edu.unicauca.reportesplusAPI.posgrados.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DestinoResponseDto {
    private String codigo;
    private String descripcion;
    private String estado;
}