/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.biblioteca;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class Biblioteca {
    private List<Publicacion> publicaciones = new ArrayList<>();

    public void agregarPublicacion(Publicacion p) {
        publicaciones.add(p);
        System.out.println("Publicacion agregada.");
    }

    public void eliminarPublicacion(String codigo) {
        publicaciones.removeIf(p -> p.getCodigo().equalsIgnoreCase(codigo));
        System.out.println("Publicacion eliminada si existia el codigo.");
    }

    public Publicacion buscarPorTitulo(String titulo) {
        for (Publicacion p : publicaciones) {
            if (p.getTitulo().equalsIgnoreCase(titulo)) {
                return p;
            }
        }
        return null;
    }

    public List<Publicacion> buscarPorAutor(String autor) {
        List<Publicacion> resultado = new ArrayList<>();
        for (Publicacion p : publicaciones) {
            if (p.getAutor().equalsIgnoreCase(autor)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public void listarPublicaciones() {
        if (publicaciones.isEmpty()) {
            System.out.println("No hay publicaciones registradas.");
        } else {
            for (Publicacion p : publicaciones) {
                p.mostrarDatos();
            }
        }
    }
    
}
