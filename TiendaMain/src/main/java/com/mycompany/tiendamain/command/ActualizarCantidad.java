
package com.mycompany.tiendamain.command;

import com.mycompany.tiendamain.cart.CarritoReceiver;
import com.mycompany.tiendamain.producto.Producto;

/**
 * ConcreteCommand: Fija una cantidad, la cual si es menor
 * o igual a 0, simplemente la elimina.
 * Guarda la cantidad previa para revertir.
 */

public class ActualizarCantidad implements Command {
    private final CarritoReceiver carrito;
    private final Producto producto;
    private final int nuevaCantidad;
    private int cantidadAnterior;
    
    public ActualizarCantidad(CarritoReceiver carrito, Producto producto, int nuevaCantidad) {
        this.carrito = carrito;
        this.producto = producto;
        this.nuevaCantidad = nuevaCantidad;
    }
    
    @Override
    public void execute() {
        cantidadAnterior = carrito.getCantidad(producto);
        carrito.actualizar(producto, nuevaCantidad);
    }
    
    @Override
    public void undo() {
        carrito.actualizar(producto, cantidadAnterior);
    }
}
