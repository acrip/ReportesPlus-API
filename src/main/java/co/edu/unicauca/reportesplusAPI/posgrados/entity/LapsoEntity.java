package co.edu.unicauca.reportesplusAPI.posgrados.entity;

import java.time.LocalDate;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LapsoEntity {

    private Integer secuencia;
    private String periodo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

}