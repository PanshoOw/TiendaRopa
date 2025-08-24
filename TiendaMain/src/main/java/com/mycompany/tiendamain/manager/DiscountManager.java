package com.mycompany.tiendamain.manager;

// Clase DiscountManager unificada

import com.mycompany.tiendamain.core.Component;
import com.mycompany.tiendamain.decorators.Descuento10Global;
import com.mycompany.tiendamain.decorators.DescuentoPorCategoria;

// Contiene tanto las reglas fijas (sistema viejo)
// como las reglas configurables con decoradores (sistema nuevo)
public class DiscountManager {
    
    // Implementacion del patron Singleton
    private static DiscountManager instance;
    
    // Configuracion dinamica (sistema nuevo con decoradores)
    private boolean activar10Global = false;  // bandera para aplicar 10% global
    private String categoriaObjetivo = null;  // categoria a la que se aplicara descuento
    private double porcentajeCategoria = 0.0; // porcentaje de descuento por categoria
    
    // Constructor privado (evita instanciar desde fuera)
    private DiscountManager() {}
    
    // Metodo para obtener la unica instancia
    public static synchronized DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }
    
    private static final int PCT_MAS_DE_3     = 10; // 10% si compra mas de 3 productos
    private static final int PCT_MUJER        = 5;  // 5% si es mujer
    private static final int PCT_TERCERA_EDAD = 10; // 10% si es tercera edad
    
    // Calcula el porcentaje total aplicable segun condiciones
    public int porcentajeAplicado(int totalItems, boolean esMujer, boolean esTerceraEdad) {
        int pct = 0;
        if (totalItems > 3) pct += PCT_MAS_DE_3;
        if (esMujer) pct += PCT_MUJER;
        if (esTerceraEdad) pct += PCT_TERCERA_EDAD;
        return pct;
    }
    
    // Calcula el monto a descontar en dinero
    public double calcularDescuento(double subtotal, int totalItems, boolean esMujer, boolean esTerceraEdad) {
        if (Double.isNaN(subtotal) || Double.isInfinite(subtotal) || subtotal < 0) {
            throw new IllegalArgumentException("Subtotal invalido.");
        }
        int pct = porcentajeAplicado(totalItems, esMujer, esTerceraEdad);
        double d = subtotal * (pct / 100.0);
        return Math.min(d, subtotal); // nunca mayor que el subtotal
    }
    
    // Devuelve un detalle de los porcentajes aplicados
    public String detallePorcentajes(int totalItems, boolean esMujer, boolean esTerceraEdad) {
        StringBuilder sb = new StringBuilder();
        boolean primero = true;
        if (totalItems > 3) {
            sb.append(PCT_MAS_DE_3).append("% (>3 prod)");
            primero = false;
        }
        if (esMujer) {
            if (!primero) sb.append(" + ");
            sb.append(PCT_MUJER).append("% (mujer)");
            primero = false;
        }
        if (esTerceraEdad) {
            if (!primero) sb.append(" + ");
            sb.append(PCT_TERCERA_EDAD).append("% (tercera edad)");
        }
        return sb.length() == 0 ? "Sin descuento fijo" : sb.toString();
    }
    
    // Calcula el total final ya con descuentos fijos aplicados
    public double totalConDescuento(double subtotal, int totalItems, boolean esMujer, boolean esTerceraEdad) {
        double d = calcularDescuento(subtotal, totalItems, esMujer, esTerceraEdad);
        double total = subtotal - d;
        return (total < 0) ? 0.0 : total;
    }
    
    
    // =====================
    //(configurable con decoradores)
    // =====================
    
    // Activa o desactiva el descuento global del 10%
    public void setActivar10Global(boolean activar) {
        this.activar10Global = activar;
    }
    
    // Configura un descuento para una categoria especifica
    public void setDescuentoCategoria(String categoria, double porcentaje) {
        this.categoriaObjetivo = categoria;
        this.porcentajeCategoria = porcentaje;
    }
    
    // Limpia la configuracion de descuentos
    public void limpiarConfiguracion() { 
        this.activar10Global = false;
        this.categoriaObjetivo = null;
        this.porcentajeCategoria = 0.0;
    }
    
    // Aplica los descuentos configurados sobre un componente (producto)
    public Component aplicarSobre(Component base) {
        Component actual = base;
        if (activar10Global) {
            actual = new Descuento10Global(actual);
        }
        if (categoriaObjetivo != null) {
            actual = new DescuentoPorCategoria(actual, categoriaObjetivo, porcentajeCategoria);
        }
        return actual;
    }
}
