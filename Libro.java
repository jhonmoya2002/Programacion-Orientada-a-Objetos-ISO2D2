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


public class Libro extends Publicacion {
    public int numeroPaginas;

    public Libro(String titulo, String autor, int anio, String codigo, String editorial, int numeroPaginas) {
        super(titulo, autor, anio, codigo, editorial);
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("LIBRO | " + titulo + " - " + autor + " (" + anioPublicacion + ") | Codigo: " + codigo + " | Editorial: " + editorial + " | Paginas: " + numeroPaginas);
    }

    @Override
    public void registrarDatos() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Titulo: "); titulo = sc.nextLine();
        System.out.print("Autor: "); autor = sc.nextLine();
        System.out.print("Año: "); anioPublicacion = Integer.parseInt(sc.nextLine());
        System.out.print("Codigo: "); codigo = sc.nextLine();
        System.out.print("Editorial: "); editorial = sc.nextLine();
        System.out.print("Numero de paginas: "); numeroPaginas = Integer.parseInt(sc.nextLine());
    }
}