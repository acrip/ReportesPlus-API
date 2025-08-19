package co.edu.unicauca.reportesplusAPI.posgrados.entity;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DestinoEntity {
    private String codigo;
    private String descripcion;
    private String estado;
}