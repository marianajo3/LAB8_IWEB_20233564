package com.example.prueba8.daos;

import com.example.prueba8.beans.Editorial;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EditorialDao extends baseDao {

    public List<Editorial> listarEditoriales() {
        List<Editorial> editoriales = new ArrayList<>();
        String sql = "SELECT id, nombre FROM editorial";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Editorial editorial = new Editorial();
                editorial.setId(rs.getInt("id"));
                editorial.setNombre(rs.getString("nombre"));
                editoriales.add(editorial);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return editoriales;
    }

    // metodos abstractos
    @Override
    public <T> boolean crear(T entidad) throws Exception {
        throw new UnsupportedOperationException("La operación 'crear' no está implementada en EditorialDao.");
    }

    @Override
    public boolean borrar(int id) throws Exception {
        throw new UnsupportedOperationException("La operación 'borrar' no está implementada en EditorialDao.");
    }
}