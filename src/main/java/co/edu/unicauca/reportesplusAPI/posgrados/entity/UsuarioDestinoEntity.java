package co.edu.unicauca.reportesplusAPI.posgrados.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioDestinoEntity {
    private Long id;
    private String usuario;
    private String idDestino;
}