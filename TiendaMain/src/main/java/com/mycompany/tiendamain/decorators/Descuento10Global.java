package com.mycompany.tiendamain.decorators;

// Clase que aplica un 10% de descuento global

import com.mycompany.tiendamain.core.Component;
import com.mycompany.tiendamain.core.Decorator;

public class Descuento10Global extends Decorator {
    
    // Constructor: recibe el componente que sera decorado
    public Descuento10Global(Component componente) {
        super(componente);    
    }
    
    // Aplica el descuento sobre el precio final del componente base
    @Override
    public double precioFinal() {
        double sinDesc = componente.precioFinal(); // precio antes de aplicar descuento
        return sinDesc * 0.90; // aplica 10% de descuento
    }
}
