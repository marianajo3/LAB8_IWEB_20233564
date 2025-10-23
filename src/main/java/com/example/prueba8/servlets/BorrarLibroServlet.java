package com.example.prueba8.servlets;

import com.example.prueba8.daos.LibroDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet(name = "BorrarLibroServlet", urlPatterns = {"/BorrarLibro"})
public class BorrarLibroServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        int idLibro = 0;
        try {
            idLibro = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de libro no válido.");
            return;
        }

        LibroDao libroDao = new LibroDao();
        String mensaje = null;

        try {
            if (libroDao.borrar(idLibro)) {
                mensaje = "Libro borrado exitosamente.";
            } else {
                mensaje = "El libro no pudo ser borrado o no se encontró.";
            }
        } catch (Exception e) {
            mensaje = "Error al borrar: " + e.getMessage();
        }

        request.getSession().setAttribute("statusMessage", mensaje);
        response.sendRedirect(request.getContextPath() + "/ListaLibros");
    }
}