//package co.edu.unicauca.reportesplusAPI.posgrados.mapper;
//
//import co.edu.unicauca.reportesplusAPI.posgrados.entity.DestinoEntity;
//import co.edu.unicauca.reportesplusAPI.posgrados.entity.LapsoEntity;
//import org.springframework.jdbc.core.RowMapper;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.time.LocalDate;
//
//public class LapsoRowMapper implements RowMapper<LapsoEntity> {
//
//    @Override
//    public LapsoEntity mapRow(ResultSet resultSet, int rowInt) throws SQLException {
//
//
//        LapsoEntity lapsoEntity = new LapsoEntity();
//
//        lapsoEntity.setVigencia(resultSet.getString("LAPSPERI"));
//        lapsoEntity.setLapso(resultSet.getString("LAPSSECU"));
//        lapsoEntity.setDescripcion(resultSet.getString("LAPSDESC"));
//        lapsoEntity.setFechaInicio(resultSet.getDate("LAPSFEIN").toLocalDate());
//        lapsoEntity.setFechaFin(resultSet.getDate("LAPSFEFI").toLocalDate());
//        lapsoEntity.setEstado(resultSet.getString("LAPSESTA"));
//
//        return lapsoEntity;
//    }
//}
