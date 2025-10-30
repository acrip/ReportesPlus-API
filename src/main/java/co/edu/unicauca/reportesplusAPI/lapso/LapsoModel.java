package co.edu.unicauca.reportesplusAPI.lapso;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LapsoModel {
    private Integer secuencia;
    private String periodo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
}
