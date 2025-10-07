package co.edu.unicauca.reportesplusAPI.posgrados.response;

import lombok.*;

import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {
    private String user;
    private Long rol;
    private List<String> destino;
}
