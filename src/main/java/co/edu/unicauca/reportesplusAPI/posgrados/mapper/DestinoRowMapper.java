//package co.edu.unicauca.reportesplusAPI.posgrados.mapper;
//
//import co.edu.unicauca.reportesplusAPI.posgrados.entity.DestinoEntity;
//import org.springframework.jdbc.core.RowMapper;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//public class DestinoRowMapper implements RowMapper<DestinoEntity> {
//
//
//    @Override
//    public DestinoEntity mapRow(ResultSet resultSet, int rowInt) throws SQLException {
//
//        DestinoEntity destinoEntity = new DestinoEntity();
//
//        destinoEntity.setCodigo(resultSet.getString("DESTCODI"));
//        destinoEntity.setDescripcion(resultSet.getString("DESTDESC"));
//        destinoEntity.setEstado(resultSet.getString("DESTESTA"));
//
//        return destinoEntity;
//    }
//
//}
