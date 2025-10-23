<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.example.prueba8.beans.Libro" %>
<%@ page import="com.example.prueba8.beans.Genero" %>
<%@ page import="com.example.prueba8.beans.Editorial" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Catálogo de Libros</title>
    <style>
        table, th, td { border: 1px solid black; border-collapse: collapse; padding: 8px; }
        .error { color: red; }
        .success { color: green; }
    </style>
</head>
<body>

<h1>Catálogo de Libros</h1>

<%
    String statusMessage = (String) session.getAttribute("statusMessage");
    if (statusMessage != null) {
        String cssClass = statusMessage.startsWith("Error") ? "error" : "success";
%>
<p class="<%= cssClass %>">
    <%= statusMessage %>
</p>
<%
        session.removeAttribute("statusMessage");
    }

    List<Libro> libros = (List<Libro>) request.getAttribute("libros");
    List<Genero> generos = (List<Genero>) request.getAttribute("generos");
    List<Editorial> editoriales = (List<Editorial>) request.getAttribute("editoriales");

    String filtroGeneroId = request.getParameter("filtroGenero");
    String filtroEditorialId = request.getParameter("filtroEditorial");
%>

<form action="ListaLibros" method="GET">
    <label for="filtroGenero">Filtrar por Género:</label>
    <select name="filtroGenero" id="filtroGenero">
        <option value="0">Todos los Géneros</option>
        <% if (generos != null) {
            for (Genero g : generos) {
                String generoIdStr = String.valueOf(g.getId());
        %>
        <option value="<%= g.getId() %>" <%= (generoIdStr.equals(filtroGeneroId) ? "selected" : "") %>>
            <%= g.getNombre() %>
        </option>
        <% }} %>
    </select>

    <label for="filtroEditorial">Filtrar por Editorial:</label>
    <select name="filtroEditorial" id="filtroEditorial">
        <option value="0">Todas las Editoriales</option>
        <% if (editoriales != null) {
            for (Editorial e : editoriales) {
                String editorialIdStr = String.valueOf(e.getId());
        %>
        <option value="<%= e.getId() %>" <%= (editorialIdStr.equals(filtroEditorialId) ? "selected" : "") %>>
            <%= e.getNombre() %>
        </option>
        <% }} %>
    </select>

    <button type="submit">Aplicar Filtros</button>
</form>

<p>
    <a href="CrearLibro">
        <button>Crear Nuevo Libro</button>
    </a>
</p>

<h2>Libros Disponibles</h2>
<% if (libros == null || libros.isEmpty()) { %>
<p>No se encontraron libros que coincidan con los filtros o la base de datos está vacía.</p>
<% } else { %>
<table border="1">
    <thead>
    <tr>
        <th>Título</th>
        <th>Autor</th>
        <th>Páginas</th>
        <th>Premios</th>
        <th>Género</th>
        <th>Editorial</th>
        <th>Acciones</th>
    </tr>
    </thead>
    <tbody>
    <%
        for (Libro libro : libros) {
    %>
    <tr>
        <td><%= libro.getTitulo() %></td>
        <td><%= libro.getAutor() %></td>
        <td><%= libro.getPaginas() %></td>
        <td><%= libro.getPremios() %></td>

        <td><%= libro.getGeneroNombre() %></td>
        <td><%= libro.getEditorialNombre() %></td>

        <td>
            <a href="BorrarLibro?id=<%= libro.getId() %>"
               onclick="return confirm('¿Está seguro de que desea borrar el libro <%= libro.getTitulo() %>?');">
                Borrar
            </a>
        </td>
    </tr>
    <% }  %>
    </tbody>
</table>
<% } %>

</body>
</html>