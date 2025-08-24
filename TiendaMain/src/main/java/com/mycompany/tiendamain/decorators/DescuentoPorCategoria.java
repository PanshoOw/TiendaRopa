package com.mycompany.tiendamain.decorators;

// Clase que aplica un descuento a productos de una categoria especifica

import com.mycompany.tiendamain.core.Component;
import com.mycompany.tiendamain.core.Decorator;

public class DescuentoPorCategoria extends Decorator {
    private final String categoriaObjetivo; // Categoria a la que se aplicara el descuento
    private final double porcentaje; // Ejemplo: 0.20 para 20%
    
    // Constructor: recibe el componente, la categoria y el porcentaje de descuento
    public DescuentoPorCategoria(Component componente, String categoriaObjetivo, double porcentaje) {
        super(componente);
        if (porcentaje < 0 || porcentaje > 1) {
            throw new IllegalArgumentException("porcentaje invalido");
        }
        this.categoriaObjetivo = categoriaObjetivo;
        this.porcentaje = porcentaje;
    }
    
    // Aplica el descuento solo si el producto pertenece a la categoria objetivo
    @Override
    public double precioFinal() {
        double sinDesc = componente.precioFinal(); // precio sin descuento
        if (componente.getCategoria().equalsIgnoreCase(categoriaObjetivo)) {
            return sinDesc * (1.0 - porcentaje); // aplica descuento
        }
        return sinDesc; // si no coincide la categoria, no hay descuento
    }
}
