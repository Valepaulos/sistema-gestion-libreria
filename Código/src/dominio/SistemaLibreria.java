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
public class SistemaLibreria extends Observable implements Serializable {
    
    private static final long serialVersionUID = 1L;
    private ArrayList<Editorial> editoriales;
    private ArrayList<Genero> generos;
    private ArrayList<Autor> autores;
    private ArrayList<Libro> libros;
    private ArrayList<Venta> ventas;
    private int numeroFacturaActual = 1;

    public SistemaLibreria() {
        this.editoriales = new ArrayList<>();
        this.generos = new ArrayList<>();
        this.autores = new ArrayList<>();
        this.libros = new ArrayList<>();
        this.ventas = new ArrayList<>();
    }

    // Métodos para gestionar editoriales
    public ArrayList<Editorial> getEditoriales() {
        return editoriales;
    }

    public void setEditoriales(ArrayList<Editorial> unasEditoriales) {
        this.editoriales = unasEditoriales;
    }

    public void agregarEditorial(Editorial unaEditorial) {
        this.getEditoriales().add(unaEditorial);
        this.setChanged();
        this.notifyObservers();
    }

    public boolean existeEditorial(String nombre) {
        boolean existe = false;
        for (Editorial editorial : editoriales) {
            if (editorial.getNombreEditorial().equalsIgnoreCase(nombre)) {
                existe = true;
            }
        }
        return existe;
    }

    //Métodos para gestionar generos
    public ArrayList<Genero> getGeneros() {
        return generos;
    }

    public void setGenero(ArrayList<Genero> unosGeneros) {
        this.generos = unosGeneros;
    }

    public void agregarGenero(Genero unGenero) {
        this.getGeneros().add(unGenero);
        this.setChanged();
        this.notifyObservers();
    }

    public boolean existeGenero(String nombre) {
        boolean existe = false;
        for (Genero genero : generos) {
            if (genero.getNombreGenero().equalsIgnoreCase(nombre)) {
                existe = true;
            }
        }
        return existe;
    }

    public String[] obtenerDescripcionGenero() {
        String[] descripciones = new String[this.generos.size()];
        for (int i = 0; i < this.generos.size(); i++) {
            descripciones[i] = this.generos.get(i).getDescripcion();
        }
        return descripciones; // Retorna el arreglo de descripciones
    }

    public Genero ubicarNombreGenero(String descripcion) {
        Genero nombre = null;
        for (Genero genero : this.generos) {
            if (genero.getDescripcion().equalsIgnoreCase(descripcion)) {
                nombre = genero; // Retorna el nombre si se encuentra la descripción
            }
        }
        return nombre;
    }

  
    public ArrayList<Autor> getAutores() {
        return autores;
    }

    public void setAutores(ArrayList<Autor> unosAutores) {
        this.autores = unosAutores;
    }

    public void agregarAutor(Autor unAutor) {
        this.getAutores().add(unAutor);
        this.setChanged();
        this.notifyObservers();
    }

    public boolean existeAutor(String nombreAutor) {
        boolean existe = false;
        for (Autor autor : autores) {
            if (autor.getNombreAutor().equalsIgnoreCase(nombreAutor)) {
                existe = true; // Si encontramos un autor con el mismo nombre, retorna true
            }
        }
        return existe;// Si no encontramos coincidencia, retorna false
    }

    
    public Genero buscarGeneroPorNombre(String nombreGenero) {
        Genero nuevo = null;
        for (Genero genero : generos) {
            if (genero.getNombreGenero().equalsIgnoreCase(nombreGenero)) {
                nuevo = genero; // Retorna el género si encuentra una coincidencia
            }
        }
        return nuevo;
    }

    public Editorial buscarEditorialPorNombre(String nombreEditorial) {
        Editorial nueva = null;
        for (Editorial editorial : editoriales) {
            if (editorial.getNombreEditorial().equalsIgnoreCase(nombreEditorial)) {
                nueva = editorial;
            }
        }
        return nueva;
    }

    public Autor buscarAutorPorNombre(String nombreAutor) {
        Autor nuevo = null;
        for (Autor autor : autores) {
            if (autor.getNombreAutor().equalsIgnoreCase(nombreAutor)) {
                nuevo = autor;
            }
        }
        return nuevo;
    }

    public String[] obtenerNacionalidadesAutores() {
        String[] nacionalidades = new String[autores.size()];
        for (int i = 0; i < autores.size(); i++) {
            nacionalidades[i] = autores.get(i).getNacionalidad();
        }
        return nacionalidades;
    }

    public String darNacionalidadDe(String unNombreAutor) {
        String nacionalidad = "";
        for (Autor autor : this.autores) {
            if (autor.getNombreAutor().equalsIgnoreCase(unNombreAutor)) {
                nacionalidad = autor.getNacionalidad(); // Retorna la descripción si se encuentra el género
            }
        }
        return nacionalidad;
    }

    public String ubicarNombreAutor(String nacionalidad) {
        String nombre = "";
        for (Autor autor : this.autores) {
            if (autor.getNacionalidad().equalsIgnoreCase(nacionalidad)) {
                nombre = autor.getNombreAutor(); // Retorna el nombre si se encuentra la descripción
            }
        }
        return nombre;
    }

    public ArrayList<Autor> obtenerAutoresPorGenero(Genero genero) {
        ArrayList<Autor> unosAutores = new ArrayList<>();

        for (Autor autor : this.autores) {
            if (autor.getGeneros().contains(genero)) { // Verifica si el autor escribe en el género
                unosAutores.add(autor);
            }
        }
        return unosAutores;

    }

    
    public ArrayList<Libro> getLibros() {
        return libros;
    }

    public void setLibros(ArrayList<Libro> unosLibros) {
        this.libros = unosLibros;
    }

    public void agregarLibro(Libro unLibro) {
        this.getLibros().add(unLibro);
        this.setChanged();
        this.notifyObservers();
    }

    public boolean existeISBN(String unISBN) {
        boolean existe = false;
        for (Libro libro : libros) {
            if (libro.getIsbn().equalsIgnoreCase(unISBN)) {
                existe = true; // Si encontramos un autor con el mismo nombre, retorna true
            }
        }
        return existe;
    }


    public String[] obtenerVentaActualLista(ArrayList<Libro> ventaActual) {
        String[] venta = new String[ventaActual.size()];
        for (int i = 0; i < ventaActual.size(); i++) {
            Libro libro = ventaActual.get(i);
            venta[i] = String.format("%d - %s - $ %.2f", libro.getCantidadFactura(), libro.getTitulo(), libro.getPrecioVenta());

        }
        return venta;
    }

    public int getNumeroFacturaActual() {
        return numeroFacturaActual;
    }

    public ArrayList<Venta> getVentas() {
        return ventas;
    }

    public void setNumeroFacturaActual(int unNumero) {
        this.numeroFacturaActual = unNumero;
    }

    public void setVentas(ArrayList<Venta> unaVenta) {
        this.ventas = unaVenta;
    }

    public void agregarVenta(Fecha fecha, String unCliente, HashMap<Libro, Integer> librosVendidos) {
        double totalVenta = 0.0;

        // Validar stock y calcular el total de la venta
        for (Libro libro : librosVendidos.keySet()) {
            int cantidad = librosVendidos.get(libro);
            if (libro.getStock() < cantidad) {
                throw new IllegalArgumentException("Stock insuficiente para el libro: " + libro.getTitulo());
            }
            libro.setStock(libro.getStock() - cantidad); // Descontar del stock
            totalVenta += libro.getPrecioVenta() * cantidad; // Calcular el subtotal
        }

        // Crear y registrar la venta
        Venta nuevaVenta = new Venta(fecha, unCliente, librosVendidos, numeroFacturaActual);
        ventas.add(nuevaVenta);
        numeroFacturaActual++;
        this.setChanged();
        this.notifyObservers();
    }

    public boolean anularVenta(int numeroFactura) {
        Venta venta = buscarVentaPorNumero(numeroFactura);
        if (venta == null) {
            return false;
        }

        for (Map.Entry<Libro, Integer> entrada : venta.getLibrosVendidos().entrySet()) {
            Libro libro = entrada.getKey();
            int cantidadVendida = entrada.getValue();
            libro.setStock(libro.getStock() + cantidadVendida);
        }

        ventas.remove(venta);
        this.setChanged();
        this.notifyObservers();
        return true;
    }

    public Venta buscarVentaPorNumero(int numeroFactura) {
        Venta nueva = null;
        for (Venta venta : ventas) {
            if (venta.getNumFactura() == numeroFactura) {
                nueva = venta;
            }
        }
        return nueva;
    }

    public Libro buscarLibroPorISBN(String isbn) {
        Libro nuevo = null;
        for (Libro libro : libros) {
            if (libro.getIsbn().equalsIgnoreCase(isbn)) {
                nuevo = libro;
            }
        }

        return nuevo;
    }

    public ArrayList<Libro> buscarLibros(String genero, String titulo, String autor) {
        ArrayList<Libro> res = new ArrayList<>();
        boolean todoVacio = genero.isEmpty() && titulo.isEmpty() && autor.isEmpty();

        if (!todoVacio) {
            for (Libro libro : libros) {
                boolean coincideGenero = genero.isEmpty() || libro.getGenero().getNombreGenero().toLowerCase().contains(genero.toLowerCase());
                boolean coincideTitulo = titulo.isEmpty() || libro.getTitulo().toLowerCase().contains(titulo.toLowerCase());
                boolean coincideAutor = autor.isEmpty() || libro.getAutor().getNombreAutor().toLowerCase().contains(autor.toLowerCase());

                if (coincideGenero && coincideTitulo && coincideAutor) {
                    res.add(libro);
                }
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(null, "Por favor, ingrese al menos un criterio de búsqueda.");
        }

        return res;
    }

}
