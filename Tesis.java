/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca;
 import java.util.Scanner;
/**
 *
 * @author USUARIO
 */
public class Tesis extends Publicacion {
    private String facultad;
    private String director;

    public Tesis(String titulo, String autor, int anio, String codigo, String editorial, String facultad, String director) {
        super(titulo, autor, anio, codigo, editorial);
        this.facultad = facultad;
        this.director = director;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("TESIS | " + titulo + " - " + autor + " (" + anioPublicacion + ") | Codigo: " + codigo + " | Editorial: " + editorial + " | Facultad: " + facultad + " | Director: " + director);
    }

    @Override
    public void registrarDatos() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Titulo: "); titulo = sc.nextLine();
        System.out.print("Autor: "); autor = sc.nextLine();
        System.out.print("Año: "); anioPublicacion = Integer.parseInt(sc.nextLine());
        System.out.print("Codigo: "); codigo = sc.nextLine();
        System.out.print("Editorial: "); editorial = sc.nextLine();
        System.out.print("Facultad: "); facultad = sc.nextLine();
        System.out.print("Director: "); director = sc.nextLine();
    }
}