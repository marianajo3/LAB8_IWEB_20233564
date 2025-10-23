// baseDao.java
package com.example.prueba8.daos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class baseDao {

    protected Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se pudo cargar el driver JDBC", e);
        }

        String url = "jdbc:mysql://localhost:3306/libreria?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&defaultAuthPlugin=mysql_native_password";
        String username = "root";
        String password = "12345678";

        return DriverManager.getConnection(url, username, password);
    }

    public abstract <T> boolean crear(T entidad) throws Exception;

    public abstract boolean borrar(int id) throws Exception;
}