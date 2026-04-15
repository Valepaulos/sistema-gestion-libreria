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
public class Editorial implements Serializable {

    private static final long serialVersionUID = 1L;
    private String nombreEditorial;
    private String pais;

    public String getNombreEditorial() {
        return nombreEditorial;
    }

    public void setNombreEditorial(String unNombreEditorial) {
        this.nombreEditorial = unNombreEditorial;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String unPais) {
        this.pais = unPais;
    }

    public Editorial(String unNombreEditorial, String unPais) {
        this.nombreEditorial = unNombreEditorial;
        this.pais = unPais;
    }

    @Override
    public String toString() {
        return nombreEditorial; // O ajusta según lo que quieras mostrar, como nombre y nacionalidad
    }

}
