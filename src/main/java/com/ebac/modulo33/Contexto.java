package com.ebac.modulo33;

import java.sql.Connection;
import java.sql.SQLException;

public class Contexto {

    public static void main (String[] args) throws ClassNotFoundException, SQLException {
        String url = "jdbc:mysql://localhost:3306/modulo33";
        String user = "root";
        String password = "root123";

        MysqlConnection mysqlConnection = new MysqlConnection();
        Connection connection = mysqlConnection.getConnection(url, user, password);

        System.out.println(connection);
    }
}
