package co.edu.unicauca.reportesplusAPI.posgrados.mapper;

import co.edu.unicauca.reportesplusAPI.posgrados.entity.DestinoEntity;
import co.edu.unicauca.reportesplusAPI.posgrados.response.DestinoResponseDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DestinoMapper {

    DestinoResponseDto toDto(DestinoEntity entity);

    List<DestinoResponseDto> toDtoList(List<DestinoEntity> entities);
}