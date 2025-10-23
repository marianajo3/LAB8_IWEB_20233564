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

@WebServlet(name = "CrearLibroServlet", urlPatterns = {"/CrearLibro"})
public class CrearLibroServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        GeneroDao generoDao = new GeneroDao();
        EditorialDao editorialDao = new EditorialDao();

        request.setAttribute("generos", generoDao.listarGeneros());
        request.setAttribute("editoriales", editorialDao.listarEditoriales());

        request.getRequestDispatcher("/WEB-INF/crear_libro.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        LibroDao libroDao = new LibroDao();

        // 1. Recoger datos del formulario
        String titulo = request.getParameter("titulo");
        String autor = request.getParameter("autor");
        int paginas = Integer.parseInt(request.getParameter("paginas"));
        int premios = Integer.parseInt(request.getParameter("premios"));
        int generoId = Integer.parseInt(request.getParameter("genero_id"));
        int editorialId = Integer.parseInt(request.getParameter("editorial_id"));

        // 2. Crear el objeto Libro
        Libro nuevoLibro = new Libro();
        nuevoLibro.setTitulo(titulo);
        nuevoLibro.setAutor(autor);
        nuevoLibro.setPaginas(paginas);
        nuevoLibro.setPremios(premios);
        nuevoLibro.setGeneroId(generoId);
        nuevoLibro.setEditorialId(editorialId);

        String mensaje;
        try {
            libroDao.crear(nuevoLibro);
            mensaje = "Libro creado exitosamente.";
        } catch (Exception e) {
            mensaje = "Error al crear el libro: " + e.getMessage();
            e.printStackTrace();
        }

        request.getSession().setAttribute("statusMessage", mensaje);
        response.sendRedirect(request.getContextPath() + "/ListaLibros");
    }
}