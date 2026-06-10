package com.ebac.modulo34.model;
import com.ebac.modulo34.dto.Direccion;
import com.ebac.modulo34.dto.Telefono;
import com.ebac.modulo34.dto.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class DireccionModel implements OperacionesCRUD<Direccion> {

    private final Connection connection;
    public DireccionModel (Connection connection){
        this.connection=connection;
    }
    @Override
    public Direccion save(Direccion direccion) throws SQLException {
        String sql = "INSERT INTO direcciones(idUsuario, calle, numero, estado) values (?, ?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, direccion.getIdUsuario());
        statement.setString(2,direccion.getCalle());
        statement.setInt(3,direccion.getNumero());
        statement.setString(4,direccion.getEstado());
        int elementosInsertados = statement.executeUpdate();
        if (elementosInsertados == 1) {
            return direccion;
        }
        throw new SQLException("Algo salió mal al ejecutar el INSERT");
    }

    @Override
    public Direccion updateById(Direccion direccion) throws SQLException {
        String sql = "UPDATE direcciones SET calle=?, numero=?, estado=? WHERE idUsuario=?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1,direccion.getCalle());
        statement.setInt(2,direccion.getNumero());
        statement.setString(3,direccion.getEstado());
        statement.setInt(4,direccion.getIdUsuario());
        int elementosInsertados = statement.executeUpdate();
        if (elementosInsertados == 1) {
            return direccion;
        }
        throw new SQLException("Algo salió mal al ejecutar el UPDATE");
    }

    @Override
    public int deleteById(int id) throws SQLException {
        String sql = "DELETE FROM direcciones WHERE idUsuario=?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1,id);
        return statement.executeUpdate();
    }

    @Override
    public Direccion getById(int id) throws SQLException {
        String sql = "SELECT * FROM direcciones WHERE idUsuario=?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1,id);
        ResultSet resultSet = statement.executeQuery();
        Direccion direccion = new Direccion();
        while (resultSet.next()){
            direccion.setIdUsuario(resultSet.getInt("idUsuario"));
            direccion.setCalle(resultSet.getString("calle"));
            direccion.setNumero(resultSet.getInt("numero"));
            direccion.setEstado(resultSet.getString("estado"));
        }
        return direccion;
    }

}
