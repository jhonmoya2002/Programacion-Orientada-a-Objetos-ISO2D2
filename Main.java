/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca;
import java.util.Scanner;
import java.util.List;
/**
 *
 * @author USUARIO
 */
public class Main {

    public static void main(String[] args) {
        Biblioteca biblio = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- BIBLIOTECA CENTRAL UNIVERSIDAD DEL PACIFICO ---");
            System.out.println("1. Agregar publicacion");
            System.out.println("2. Eliminar publicacion por codigo");
            System.out.println("3. Buscar por titulo");
            System.out.println("4. Buscar por autor");
            System.out.println("5. Listar todas");
            System.out.println("0. Salir");
            System.out.print("Elige: ");
            opcion = Integer.parseInt(sc.nextLine());

            if (opcion == 1) {
                System.out.println("1. Libro  2. Revista  3. Tesis");
                int tipo = Integer.parseInt(sc.nextLine());
                Publicacion p = null;
                if (tipo == 1) {
                    p = new Libro("", "", 0, "", "", 0);
                } else if (tipo == 2) {
                    p = new Revista("", "", 0, "", "", 0, 0);
                } else if (tipo == 3) {
                    p = new Tesis("", "", 0, "", "", "", "");
                }
                if (p != null) {
                    p.registrarDatos();
                    biblio.agregarPublicacion(p);
                }
            } else if (opcion == 2) {
                System.out.print("Codigo a eliminar: ");
                biblio.eliminarPublicacion(sc.nextLine());
            } else if (opcion == 3) {
                System.out.print("Titulo: ");
                Publicacion e = biblio.buscarPorTitulo(sc.nextLine());
                if (e != null) e.mostrarDatos();
                else System.out.println("No encontrada.");
            } else if (opcion == 4) {
                System.out.print("Autor: ");
                List<Publicacion> res = biblio.buscarPorAutor(sc.nextLine());
                if (res.isEmpty()) System.out.println("No encontrada.");
                else for (Publicacion p : res) p.mostrarDatos();
            } else if (opcion == 5) {
                biblio.listarPublicaciones();
            }
        } while (opcion != 0);

        System.out.println("Gracias, hasta luego.");
    }
}

