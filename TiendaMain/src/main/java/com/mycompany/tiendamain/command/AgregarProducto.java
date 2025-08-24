
package com.mycompany.tiendamain.command;

import com.mycompany.tiendamain.cart.CarritoReceiver;
import com.mycompany.tiendamain.producto.Producto;

/**
 * ConcreteCommand: Agrega una cantidad de un producto determinado.
 * Guarda la cantidad anterior para poder revertir.
 */

public class AgregarProducto implements Command {
    private final CarritoReceiver carrito;
    private final Producto producto;
    private final int cantidad;
    private int cantidadAnterior;
    
    public AgregarProducto(CarritoReceiver carrito, Producto producto, int cantidad) {
        this.carrito = carrito;
        this.producto = producto;
        this.cantidad = cantidad;
    }
    
    @Override
    public void execute() {
        cantidadAnterior = carrito.getCantidad(producto);
        carrito.agregar(producto, cantidad);
    }
    
    @Override
    public void undo() {
        carrito.actualizar(producto, cantidadAnterior);                 // Restaurar a cantidadAnterior, y en caso de haber sido 0, equivale a quitar
    }
}
