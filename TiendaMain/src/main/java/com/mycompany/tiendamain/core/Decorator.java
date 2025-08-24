package com.mycompany.tiendamain.core;

// Clase abstracta Decorator
// Implementa la interfaz Component y sirve como base
// para todos los decoradores de descuentos.
public abstract class Decorator implements Component  {
    
    // Componente base que sera decorado
    protected final Component componente;
    
    // Constructor: recibe el componente que se va a decorar
    public Decorator(Component componente) {
        this.componente = componente;
    }
    
    // Retorna la categoria del componente original
    @Override
    public String getCategoria() {
        return componente.getCategoria();
    }
    
    // Retorna el nombre del componente original
    @Override
    public String getNombre() {
        return componente.getNombre();
    }
    
    // Retorna el precio base del componente original
    @Override
    public double getPrecioBase() {
        return componente.getPrecioBase();
    }
}
