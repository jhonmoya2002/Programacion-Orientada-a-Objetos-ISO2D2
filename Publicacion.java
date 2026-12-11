/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca;

/**
 *
 * @author USUARIO
 */
public abstract class Publicacion {
    protected String titulo;
    protected String autor;
    protected int anioPublicacion;
    protected String codigo;
    protected String editorial;

    public Publicacion(String titulo, String autor, int anioPublicacion, String codigo, String editorial) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.codigo = codigo;
        this.editorial = editorial;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getCodigo() { return codigo; }

    public abstract void mostrarDatos();
    public abstract void registrarDatos();
}