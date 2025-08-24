
package com.mycompany.tiendamain.cart;

import com.mycompany.tiendamain.producto.Producto;
import java.util.List;

/**
 * Receiver: Envuelve las dos listas del carrito (existentes en Main).
 * Provee agregar, quitar y actualizar trabajando sobre esas listas.
 * 
 * Aprendizaje clave: Tener un Receiver evita que cada Command repita
 * lógica y mantiene el 'undo' mucho más claro.
 */

public class CarritoReceiver {
    private final List<Producto> productos;
    private final List<Integer> cantidades;
    
    public CarritoReceiver(List<Producto> productos, List<Integer> cantidades) {
        this.productos = productos;
        this.cantidades = cantidades;
    }
    
    /* Agrega cantidad, y si el producto ya existe, acumula */
    public void agregar(Producto p, int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        int idx = productos.indexOf(p);
        if (idx >= 0) {
            cantidades.set(idx, cantidades.get(idx) + cantidad);
        } else {
            productos.add(p);
            cantidades.add(cantidad);
        }
    }
    
    /* Quita por completo un producto, en caso de estar */
    public void quitar(Producto p) {
        int idx = productos.indexOf(p);
        if (idx >= 0) {
            productos.remove(idx);
            cantidades.remove(idx);
        }
    }
    
    /* Fija una cantidad, en caso de ser menor o igual a cero, elimina el producto */
    public void actualizar(Producto p, int nuevaCantidad) {
        int idx = productos.indexOf(p);
        if (idx >= 0) {
            if (nuevaCantidad <= 0) {
                productos.remove(idx);
                cantidades.remove(idx);
            } else {
                cantidades.set(idx, nuevaCantidad);
            }
        }
    }
    
    /* Cantidad actual, y en caso de no estar retorna 0 */
    public int getCantidad(Producto p) {
        int idx = productos.indexOf(p);
        return (idx >= 0) ? cantidades.get(idx) : 0;
    }
}
