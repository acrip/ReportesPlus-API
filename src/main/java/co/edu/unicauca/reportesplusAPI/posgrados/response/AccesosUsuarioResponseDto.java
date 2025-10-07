package co.edu.unicauca.reportesplusAPI.posgrados.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccesosUsuarioResponseDto {
    private String usuario;
    private List<String> idDestinos;
}