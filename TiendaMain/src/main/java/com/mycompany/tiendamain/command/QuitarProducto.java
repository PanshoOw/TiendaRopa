
package com.mycompany.tiendamain.command;

import com.mycompany.tiendamain.cart.CarritoReceiver;
import com.mycompany.tiendamain.producto.Producto;

/** ConcreteCommand: Quita por completo un producto.
 * Guarda la cantidad previa para reponerla en undo().
 */

public class QuitarProducto implements Command {
    private final CarritoReceiver carrito;
    private final Producto producto;
    private int cantidadAnterior;
    
    public QuitarProducto(CarritoReceiver carrito, Producto producto) {
        this.carrito = carrito;
        this.producto = producto;
    }
    
    @Override
    public void execute() {
       cantidadAnterior = carrito.getCantidad(producto);
       carrito.quitar(producto);
    }
    
    @Override
    public void undo() {
       if (cantidadAnterior > 0) {
           carrito.actualizar(producto, cantidadAnterior);
       }
    }
}
