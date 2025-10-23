package com.example.prueba8.daos;

import com.example.prueba8.beans.Genero;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class GeneroDao extends baseDao {

    public List<Genero> listarGeneros() {
        List<Genero> generos = new ArrayList<>();
        String sql = "SELECT id, nombre FROM genero";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Genero genero = new Genero();
                genero.setId(rs.getInt("id"));
                genero.setNombre(rs.getString("nombre"));
                generos.add(genero);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return generos;
    }

    // metodo abstracto
    @Override
    public <T> boolean crear(T entidad) throws Exception {
        throw new UnsupportedOperationException("La operación 'crear' no está implementada en GeneroDao.");
    }

    @Override
    public boolean borrar(int id) throws Exception {
        throw new UnsupportedOperationException("La operación 'borrar' no está implementada en GeneroDao.");
    }
}