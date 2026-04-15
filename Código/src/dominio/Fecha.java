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
public class Fecha implements Serializable {

    private static final long serialVersionUID = 1L;
    private int dia;
    private int mes;
    private int anio;

    public int getDia() {
        return dia;
    }

    public void setDia(int unDia) {
        this.dia = unDia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int unMes) {
        this.mes = unMes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int unAnio) {
        this.anio = unAnio;
    }

    public Fecha(int unDia, int unMes, int unAnio) {
        this.dia = unDia;
        this.mes = unMes;
        this.anio = unAnio;
    }

    @Override
    public String toString() {
        return this.getDia() + "/" + this.getMes() + "/" + this.getAnio();
    }

}
