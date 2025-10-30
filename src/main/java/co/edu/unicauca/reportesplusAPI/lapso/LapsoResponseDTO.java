package co.edu.unicauca.reportesplusAPI.lapso;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LapsoResponseDTO {
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
}
