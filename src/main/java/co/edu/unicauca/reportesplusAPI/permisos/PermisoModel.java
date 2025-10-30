package co.edu.unicauca.reportesplusAPI.permisos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermisoModel {

    private Long id;
    private String idUsuario;
    private String idDestino;
    private String destino;
    private String correo;
    private String rol;
}