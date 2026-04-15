/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.io.Serializable;

/**
 *
 * @author Vale Paulos
 */
public class Genero implements Serializable {

    private static final long serialVersionUID = 1L;
    private String nombreGenero;
    private String descripcion;

    public String getNombreGenero() {
        return nombreGenero;
    }

    public void setNombreGenero(String unNombreGenero) {
        this.nombreGenero = unNombreGenero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String unaDescripcion) {
        this.descripcion = unaDescripcion;
    }

    public Genero(String unNombreGenero, String unaDescripcion) {
        this.nombreGenero = unNombreGenero;
        this.descripcion = unaDescripcion;
    }

    @Override
    public String toString() {
        return getNombreGenero(); // Devuelve solo el nombre para mostrarlo en la lista
    }
}
