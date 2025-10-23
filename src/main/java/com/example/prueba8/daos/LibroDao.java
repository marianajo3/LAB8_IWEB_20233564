package com.example.prueba8.daos;

import com.example.prueba8.beans.Libro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDao extends baseDao {

    private static final String SQL_LISTAR_BASE =
            "SELECT l.id AS libro_id, l.titulo, l.autor, l.paginas, l.premios, " +
                    "g.id AS genero_id, g.nombre AS genero_nombre, " +
                    "e.id AS editorial_id, e.nombre AS editorial_nombre " +
                    "FROM libro l " +
                    "JOIN genero g ON l.genero_id = g.id " +
                    "JOIN editorial e ON l.editorial_id = e.id";

    private static final String SQL_INSERTAR_LIBRO =
            "INSERT INTO libro (titulo, autor, paginas, premios, genero_id, editorial_id) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String SQL_BORRAR_LIBRO =
            "DELETE FROM libro WHERE id = ?";
    private static final String SQL_OBTENER_PREMIOS =
            "SELECT premios FROM libro WHERE id = ?";


    // ------------------- Métodos CRUD (Crear/Borrar) -------------------

    @Override
    public <T> boolean crear(T entidad) throws Exception {
        if (!(entidad instanceof Libro)) {
            throw new IllegalArgumentException("La entidad proporcionada no es de tipo Libro.");
        }
        Libro libro = (Libro) entidad;

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERTAR_LIBRO)) {
            stmt.setString(1, libro.getTitulo());
            stmt.setString(2, libro.getAutor());
            stmt.setInt(3, libro.getPaginas());
            stmt.setInt(4, libro.getPremios());
            stmt.setInt(5, libro.getGeneroId());
            stmt.setInt(6, libro.getEditorialId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new Exception("Error al crear el libro: " + e.getMessage());
        }
    }

    @Override
    public boolean borrar(int idLibro) throws Exception {
        if (getPremios(idLibro) > 0) {
            throw new Exception("ERROR: El libro no puede ser borrado porque tiene premios asociados.");
        }

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_BORRAR_LIBRO)) {
            stmt.setInt(1, idLibro);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new Exception("Error al borrar el libro: " + e.getMessage());
        }
    }

    private int getPremios(int idLibro) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_OBTENER_PREMIOS)) {

            stmt.setInt(1, idLibro);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }


    private Libro mapearLibro(ResultSet rs) throws SQLException {
        Libro libro = new Libro();

        libro.setId(rs.getInt("libro_id"));

        libro.setTitulo(rs.getString("titulo"));
        libro.setAutor(rs.getString("autor"));
        libro.setPaginas(rs.getInt("paginas"));
        libro.setPremios(rs.getInt("premios"));

        libro.setGeneroId(rs.getInt("genero_id"));
        libro.setEditorialId(rs.getInt("editorial_id"));

        libro.setGeneroNombre(rs.getString("genero_nombre"));
        libro.setEditorialNombre(rs.getString("editorial_nombre"));

        return libro;
    }

    public List<Libro> listarLibrosFiltrados(Integer idGenero, Integer idEditorial) {
        List<Libro> libros = new ArrayList<>();
        StringBuilder sql = new StringBuilder(SQL_LISTAR_BASE);
        List<Integer> params = new ArrayList<>();

        if ((idGenero != null && idGenero > 0) || (idEditorial != null && idEditorial > 0)) {
            sql.append(" WHERE 1=1");
        }

        if (idGenero != null && idGenero > 0) {
            sql.append(" AND l.genero_id = ?");
            params.add(idGenero);
        }

        if (idEditorial != null && idEditorial > 0) {
            sql.append(" AND l.editorial_id = ?");
            params.add(idEditorial);
        }

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setInt(i + 1, params.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    libros.add(mapearLibro(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error SQL en listarLibrosFiltrados:");
            e.printStackTrace();
        }
        return libros;
    }

}