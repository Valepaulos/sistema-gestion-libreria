/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.awt.Image;
import java.io.Serializable;

/**
 *
 * @author Vale Paulos
 */
public class Libro implements Serializable {

    private static final long serialVersionUID = 1L;
    private Editorial editorial;
    private Genero genero;
    private Autor autor;
    private String isbn;
    private String titulo;
    private double precioCosto;
    private double precioVenta;
    private int stock;
    private int cantidadFactura;
    private transient Image foto;

    public Image getFoto() {
        return foto;
    }

    public void setFoto(Image unaFoto) {
        this.foto = unaFoto;
    }

    public int getCantidadFactura() {
        return cantidadFactura;
    }

    public void setCantidadFactura(int unaCantidadFactura) {
        this.cantidadFactura = unaCantidadFactura;
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setEditorial(Editorial unaEditorial) {
        this.editorial = unaEditorial;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero unGenero) {
        this.genero = unGenero;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor unAutor) {
        this.autor = unAutor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String unIsbn) {
        this.isbn = unIsbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String unTitulo) {
        this.titulo = unTitulo;
    }

    public double getPrecioCosto() {
        return precioCosto;
    }

    public void setPrecioCosto(double unPrecioCosto) {
        this.precioCosto = unPrecioCosto;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double unPrecioVenta) {
        this.precioVenta = unPrecioVenta;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int unStock) {
        this.stock = unStock;
    }

    public Libro(String unTitulo, String unIsbn, double unPrecioCosto, double unPrecioVenta, int unStock, Editorial unaEditorial, Genero unGenero, Autor unAutor, Image unaFoto) {
        this.editorial = unaEditorial;
        this.genero = unGenero;
        this.autor = unAutor;
        this.isbn = unIsbn;
        this.titulo = unTitulo;
        this.precioCosto = unPrecioCosto;
        this.precioVenta = unPrecioVenta;
        this.stock = unStock;
        this.cantidadFactura = 0;
        this.foto = unaFoto;
    }

    public int compareTo(Libro l) {
        return this.titulo.compareToIgnoreCase(l.getTitulo());
    }
    
    @Override
    public String toString() {
        return this.getIsbn() + " - " + this.getTitulo();
    }

    public void aumentarCantidadEnFactura() {
        setCantidadFactura(this.cantidadFactura += 1);
    }

    public void restarCantidadFactura() {
        if (cantidadFactura > 0) {
            cantidadFactura--;
        }
    }

}
