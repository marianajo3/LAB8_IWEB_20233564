package com.example.prueba8.beans;

public class Libro {
    private int id;
    private String titulo;
    private String autor;
    private int paginas;
    private int premios;
    private int generoId;
    private int editorialId;

    private String generoNombre;
    private String editorialNombre;

    // Getters y Setters
    public int getId() {
        return id; }
    public void setId(int id) {
        this.id = id;}
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public int getPaginas() { return paginas; }
    public void setPaginas(int paginas) { this.paginas = paginas; }
    public int getPremios() { return premios; }
    public void setPremios(int premios) { this.premios = premios; }
    public int getGeneroId() { return generoId; }
    public void setGeneroId(int generoId) { this.generoId = generoId; }
    public int getEditorialId() { return editorialId; }
    public void setEditorialId(int editorialId) { this.editorialId = editorialId; }
    public String getGeneroNombre() { return generoNombre; }
    public void setGeneroNombre(String generoNombre) { this.generoNombre = generoNombre; }
    public String getEditorialNombre() { return editorialNombre; }
    public void setEditorialNombre(String editorialNombre) { this.editorialNombre = editorialNombre; }
}