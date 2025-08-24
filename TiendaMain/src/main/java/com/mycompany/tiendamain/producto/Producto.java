package com.mycompany.tiendamain.producto;

// Clase Producto

import com.mycompany.tiendamain.core.Component;

// Representa un producto concreto que se vende en la tienda.
// Implementa la interfaz Component.
public class Producto implements Component {
    private final int id;
    private final String nombre;
    private final String categoria;
    private final double precioBase;

    // Constructor de Producto
    // id: identificador unico del producto
    // nombre: nombre del producto
    // categoria: categoria del producto (ej: ropa, calzado, accesorios)
    // precioBase: precio base sin descuentos
    public Producto(int id, String nombre, String categoria, double precioBase) {
        if (precioBase < 0) throw new IllegalArgumentException("precio base negativo");
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precioBase = precioBase;
    }

    // Devuelve el ID del producto
    public int getId() { return id; }

    // Devuelve el nombre del producto
    @Override
    public String getNombre() { return nombre; }

    // Devuelve la categoria del producto
    @Override
    public String getCategoria() { return categoria; }

    // Devuelve el precio base del producto
    @Override
    public double getPrecioBase() { return precioBase; }

    // Precio final: en Producto basico es igual al precio base
    @Override
    public double precioFinal() {
        return precioBase;
    }

    // Representacion en texto del producto
    @Override
    public String toString() {
        return "Producto{id=" + id + ", nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", base=" + precioBase + "}";
    }
}
