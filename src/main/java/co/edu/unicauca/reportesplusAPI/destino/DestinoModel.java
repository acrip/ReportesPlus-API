package co.edu.unicauca.reportesplusAPI.destino;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DestinoModel {

    private String destCodi;
    private String destDesc;
    private String destTipo;
}