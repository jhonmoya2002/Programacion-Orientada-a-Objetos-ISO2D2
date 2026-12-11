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
public class Revista extends Publicacion {
    private int volumen;
    private int numeroEdicion;

    public Revista(String titulo, String autor, int anio, String codigo, String editorial, int volumen, int numeroEdicion) {
        super(titulo, autor, anio, codigo, editorial);
        this.volumen = volumen;
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("REVISTA | " + titulo + " - " + autor + " (" + anioPublicacion + ") | Codigo: " + codigo + " | Editorial: " + editorial + " | Volumen: " + volumen + " | Edicion: " + numeroEdicion);
    }

    @Override
    public void registrarDatos() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Titulo: "); titulo = sc.nextLine();
        System.out.print("Autor: "); autor = sc.nextLine();
        System.out.print("Año: "); anioPublicacion = Integer.parseInt(sc.nextLine());
        System.out.print("Codigo: "); codigo = sc.nextLine();
        System.out.print("Editorial: "); editorial = sc.nextLine();
        System.out.print("Volumen: "); volumen = Integer.parseInt(sc.nextLine());
        System.out.print("Numero de edicion: "); numeroEdicion = Integer.parseInt(sc.nextLine());
    }
}
   