/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.util.Comparator;

/**
 *
 * @author Vale Paulos
 */
public class Criterior implements Comparator<Venta>{
    @Override
    public int compare(Venta v1, Venta v2){
        return v2.getNumFactura() - v1.getNumFactura();
    }
}
