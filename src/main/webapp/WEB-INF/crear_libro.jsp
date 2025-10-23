<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.example.prueba8.beans.Genero" %>
<%@ page import="com.example.prueba8.beans.Editorial" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Crear Libro</title>
</head>
<body>

<h1>Agregar Nuevo Libro</h1>
<a href="ListaLibros">Volver al Catálogo</a>
<hr>

<%
    List<Genero> generos = (List<Genero>) request.getAttribute("generos");
    List<Editorial> editoriales = (List<Editorial>) request.getAttribute("editoriales");
%>

<form action="CrearLibro" method="post">

    <div><label>Título:</label><input type="text" name="titulo" required></div>
    <div><label>Autor:</label><input type="text" name="autor" required></div>
    <div><label>Páginas:</label><input type="number" name="paginas" required min="1"></div>
    <div><label>Premios:</label><input type="number" name="premios" required min="0" value="0"></div>

    <div>
        <label>Género:</label>
        <select name="genero_id" required>
            <option value="">-- Seleccione Género --</option>
            <% for (Genero g : generos) { %>
            <option value="<%= g.getId() %>"><%= g.getNombre() %></option>
            <% } %>
        </select>
    </div>

    <div>
        <label>Editorial:</label>
        <select name="editorial_id" required>
            <option value="">-- Seleccione Editorial --</option>
            <% for (Editorial e : editoriales) { %>
            <option value="<%= e.getId() %>"><%= e.getNombre() %></option>
            <% } %>
        </select>
    </div>

    <button type="submit">Guardar Libro</button>
</form>

</body>
</html>
