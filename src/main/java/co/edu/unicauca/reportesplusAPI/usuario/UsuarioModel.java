package co.edu.unicauca.reportesplusAPI.usuario;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioModel {

    private Long idUsuario;
    private String nombre;
    private String correo;
    private Long idRol;
}