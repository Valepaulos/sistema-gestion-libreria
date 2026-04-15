/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.io.Serializable;
import java.util.*;

/**
 *
 * @author Vale Paulos
 */
public class Autor implements Serializable {

    private static final long serialVersionUID = 1L;
    private String nombreAutor;
    private String nacionalidad;
    private ArrayList<Genero> generos;

    public String getNombreAutor() {
        return nombreAutor;
    }

    public void setNombreAutor(String unNombreAutor) {
        this.nombreAutor = unNombreAutor;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String unaNacionalidad) {
        this.nacionalidad = unaNacionalidad;
    }

    public ArrayList<Genero> getGeneros() {
        return generos;
    }

    public void setGenero(ArrayList<Genero> unosGeneros) {
        this.generos = unosGeneros;
    }

    public Autor(String unNombreAutor, String unaNacionalidad, ArrayList<Genero> unosGeneros) {
        this.nombreAutor = unNombreAutor;
        this.nacionalidad = unaNacionalidad;
        this.generos = new ArrayList<>(unosGeneros);
    }

    // Método para agregar un género al ArrayList de géneros
    public void agregarGenero(Genero genero) {
        if (!generos.contains(genero)) { // Verifica que el género no esté duplicado
            generos.add(genero);
        }
    }

    public void eliminarGenero(Genero genero) {
        generos.remove(genero); // Remueve el género si está en la lista
    }

    @Override
    public String toString() {
        return nombreAutor; // O ajusta según lo que quieras mostrar, como nombre y nacionalidad
    }

}
