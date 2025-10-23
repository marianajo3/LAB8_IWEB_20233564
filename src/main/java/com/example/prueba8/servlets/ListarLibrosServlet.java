package com.example.prueba8.servlets;

import com.example.prueba8.daos.LibroDao;
import com.example.prueba8.daos.GeneroDao;
import com.example.prueba8.daos.EditorialDao;
import com.example.prueba8.beans.Libro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ListarLibrosServlet", urlPatterns = {"/ListaLibros"})
public class ListarLibrosServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        LibroDao libroDao = new LibroDao();
        GeneroDao generoDao = new GeneroDao();
        EditorialDao editorialDao = new EditorialDao();

        Integer idGenero = null;
        Integer idEditorial = null;

        try {
            String generoParam = request.getParameter("filtroGenero");
            if (generoParam != null && !generoParam.isEmpty() && !generoParam.equals("0")) {
                idGenero = Integer.parseInt(generoParam);
            }

            String editorialParam = request.getParameter("filtroEditorial");
            if (editorialParam != null && !editorialParam.isEmpty() && !editorialParam.equals("0")) {
                idEditorial = Integer.parseInt(editorialParam);
            }
        } catch (NumberFormatException e) {
        }

        List<Libro> libros = libroDao.listarLibrosFiltrados(idGenero, idEditorial);

        request.setAttribute("libros", libros);
        request.setAttribute("generos", generoDao.listarGeneros());
        request.setAttribute("editoriales", editorialDao.listarEditoriales());

        request.getRequestDispatcher("/WEB-INF/libros.jsp").forward(request, response);
    }
}