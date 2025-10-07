package co.edu.unicauca.reportesplusAPI.posgrados.mapper;

import co.edu.unicauca.reportesplusAPI.posgrados.entity.MovimientoEntity;
import co.edu.unicauca.reportesplusAPI.posgrados.response.MovimientoResponseDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovimientoMapper {

//    @Mapping(source = "tipoDocumento", target = "tipoDocumento")
//    @Mapping(source = "idMovimiento", target = "idMovimiento")
//    @Mapping(source = "fechaMovimiento", target = "fechaMovimiento")
//    @Mapping(source = "cuentaMovimiento", target = "cuentaMovimiento")
//    @Mapping(source = "observacion", target = "observacion")
//    @Mapping(source = "idTercero", target = "idTercero")
//    @Mapping(source = "tercero", target = "tercero")
//    @Mapping(source = "valorMovimiento", target = "valorMovimiento")
    MovimientoResponseDto toDto(MovimientoEntity entity);

    List<MovimientoResponseDto> toDtoList(List<MovimientoEntity> entities);
}