//package co.edu.unicauca.reportesplusAPI.posgrados.mapper;
//
//import co.edu.unicauca.reportesplusAPI.posgrados.response.MovimientoResponseDto;
//import co.edu.unicauca.reportesplusAPI.reportePosgrados.codigos.DAO.CodigoEntity;
//import org.springframework.jdbc.core.RowMapper;
//
//import java.math.BigDecimal;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.Date;
//
//public class MovimientoRowMapper implements RowMapper<MovimientoResponseDto> {
//    @Override
//    public MovimientoResponseDto mapRow(ResultSet resultSet, int rowInt) throws SQLException {
//
//        MovimientoResponseDto movimiento = new MovimientoResponseDto();
//
//        movimiento.setTipoDocumento(resultSet.getString("MODETIDO"));
//        movimiento.setIdMovimiento(resultSet.getInt("MODENUME"));
//        movimiento.setFechaMovimiento(resultSet.getDate("MODEFECH").toLocalDate());
//        movimiento.setCuentaMovimiento(resultSet.getString("MODECUMO"));
//        movimiento.setObservacion(resultSet.getString("MODEOBSE"));
//        movimiento.setIdTercero(resultSet.getInt("MODETERC"));
//        movimiento.setTercero(resultSet.getString("TERCDESC"));
//        movimiento.setValorMovimiento(resultSet.getBigDecimal("MODEVALO"));
//        return movimiento;
//    }
//}
