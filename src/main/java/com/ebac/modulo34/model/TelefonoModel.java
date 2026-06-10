package com.ebac.modulo34.model;
import com.ebac.modulo34.dto.Telefono;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TelefonoModel implements OperacionesCRUD<Telefono>{

    private Connection connection;

    public TelefonoModel(Connection connection) {
        this.connection = connection;
    }

    @Override
    //public Telefono save(Telefono telefono) {return null;}
    public Telefono save(Telefono telefono) throws SQLException {
        String sql = "INSERT INTO telefonos(idUsuario, numero, tipo) values (?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, telefono.getIdUsuario());
        statement.setString(2,telefono.getNumero());
        statement.setString(3,telefono.getTipo());
        int elementosInsertados = statement.executeUpdate();
        if (elementosInsertados == 1) {
            return telefono;
        }
        throw new SQLException("Algo salió mal al ejecutar el INSERT");
    }

    @Override
    //public Telefono updateById(Telefono telefono) {return null;}
    public Telefono updateById(Telefono telefono) throws SQLException {
        String sql = "UPDATE telefonos SET numero=?, tipo=? WHERE idUsuario=?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, telefono.getNumero());
        statement.setString(2,telefono.getTipo());
        statement.setInt(3,telefono.getIdUsuario());
        int elementosInsertados = statement.executeUpdate();
        if (elementosInsertados == 1) {
            return telefono;
        }
        throw new SQLException("Algo salió mal al ejecutar el UPDATE");
    }

    @Override
    //public int deleteById(int id) {return 0;}
    public int deleteById(int id) throws SQLException {
        String sql = "DELETE FROM telefonos WHERE idUsuario=?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1,id);
        return statement.executeUpdate();
    }

    @Override
    //public Telefono getById(int id) {return null;}
    public Telefono getById(int id) throws SQLException {
        String sql = "SELECT * FROM telefonos WHERE idUsuario=?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1,id);
        ResultSet resultSet = statement.executeQuery();
        Telefono telefono = new Telefono();
        while (resultSet.next()){
            telefono.setIdUsuario(resultSet.getInt("idUsuario"));
            telefono.setNumero(resultSet.getString("numero"));
            telefono.setTipo(resultSet.getString("tipo"));
        }
        return telefono;
    }
}
