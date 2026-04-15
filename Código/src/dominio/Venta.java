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
public class Venta implements Serializable {

    private static final long serialVersionUID = 1L;
    private Fecha fecha;
    private String cliente;
    private int numFactura;
    private HashMap<Libro, Integer> librosVendidos;
    private double total;

    public HashMap<Libro, Integer> getLibrosVendidos() {
        return librosVendidos;
    }

    public void setLibrosVendidos(HashMap<Libro, Integer> unosLibrosVendidos) {
        this.librosVendidos = unosLibrosVendidos;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double unTotal) {
        this.total = unTotal;
    }

    public Fecha getFecha() {
        return fecha;
    }

    public void setFecha(Fecha unaFecha) {
        this.fecha = unaFecha;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String unCliente) {
        this.cliente = unCliente;
    }

    public int getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(int unNumFactura) {
        this.numFactura = unNumFactura;
    }

    private double calcularTotal() {
        double untotal = 0.0;
        for (Libro libro : librosVendidos.keySet()) {
            int cantidad = librosVendidos.get(libro); // Cantidad asociada al libro
            untotal += libro.getPrecioVenta() * cantidad;
        }
        return untotal;
    }

    public Venta(Fecha unaFecha, String unCliente, HashMap<Libro, Integer> unosLibros, int numeroDeFactura) {
        this.fecha = unaFecha;
        this.cliente = unCliente;
        this.numFactura = numeroDeFactura;
        this.librosVendidos = new HashMap<>(unosLibros);
        this.total = calcularTotal();
    }

}
