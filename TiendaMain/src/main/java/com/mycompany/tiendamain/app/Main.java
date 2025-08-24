package com.mycompany.tiendamain.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Dominio
import com.mycompany.tiendamain.producto.Producto;

// Pricing (Decorator vía manager)
import com.mycompany.tiendamain.core.Component;
import com.mycompany.tiendamain.manager.DiscountManager;

// Command + Receiver
import com.mycompany.tiendamain.command.Invoker;
import com.mycompany.tiendamain.command.AgregarProducto;
import com.mycompany.tiendamain.command.QuitarProducto;
import com.mycompany.tiendamain.command.ActualizarCantidad;
import com.mycompany.tiendamain.cart.CarritoReceiver;

public class Main {

    // Catálogo
    private static final List<Producto> CATALOGO = new ArrayList<Producto>();

    // Carrito con dos listas paralelas 
    private static final ArrayList<Producto> CARRITO_PRODUCTOS = new ArrayList<Producto>();
    private static final ArrayList<Integer>  CARRITO_CANTIDADES = new ArrayList<Integer>();

    // DiscountManager Singleton Lazy Initialization
    private static final DiscountManager DM = DiscountManager.getInstance();

    public static void main(String[] args) {
        // Command
        Invoker invoker = new Invoker();
        CarritoReceiver receiver = new CarritoReceiver(CARRITO_PRODUCTOS, CARRITO_CANTIDADES);

        // Datos de ejemplo
        cargarCatalogoEjemplo();

        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Elige una opción: ");

            switch (opcion) {
                case 1: { // Ver catálogo y agregar
                    Producto p = seleccionarProductoDelCatalogo(sc);
                    int cant = leerEntero(sc, "Cantidad a agregar: ");
                    invoker.run(new AgregarProducto(receiver, p, cant));
                    System.out.println("Producto agregado.");
                    mostrarCarritoYTotal();
                    break;
                }
                case 2: { // Ver carrito y total
                    mostrarCarritoYTotal();
                    break;
                }
                case 3: { // Quitar producto del carrito
                    if (CARRITO_PRODUCTOS.isEmpty()) {
                        System.out.println("Carrito vacío.");
                        break;
                    }
                    Producto p = seleccionarProductoDelCarrito(sc);
                    invoker.run(new QuitarProducto(receiver, p));
                    System.out.println("Producto quitado.");
                    mostrarCarritoYTotal();
                    break;
                }
                case 4: { // Actualizar cantidad
                    if (CARRITO_PRODUCTOS.isEmpty()) {
                        System.out.println("Carrito vacío.");
                        break;
                    }
                    Producto p = seleccionarProductoDelCarrito(sc);
                    int nueva = leerEntero(sc, "Nueva cantidad (<=0 elimina): ");
                    invoker.run(new ActualizarCantidad(receiver, p, nueva));
                    System.out.println("Cantidad actualizada.");
                    mostrarCarritoYTotal();
                    break;
                }
                case 5: { // Configuración de descuentos
                    menuDescuentos(sc);
                    break;
                }
                case 6: { // Emitir boleta (con descuentos configurables aplicados)
                    emitirBoleta();
                    break;
                }
                case 8: { // Deshacer
                    System.out.println(invoker.undo() ? "Última acción deshecha." : "Nada que deshacer.");
                    mostrarCarritoYTotal();
                    break;
                }
                case 9: { // Rehacer
                    System.out.println(invoker.redo() ? "Acción rehecha." : "Nada que rehacer.");
                    mostrarCarritoYTotal();
                    break;
                }
                case 0: {
                    System.out.println("Saliendo...");
                    break;
                }
                default: {
                    System.out.println("Opción no válida.");
                    break;
                }
            }

        } while (opcion != 0);

        sc.close();
    }

    // ----------- UI - Utilidades ------------
    private static void mostrarMenu() {
        System.out.println("\n===== MENÚ TIENDA =====");
        System.out.println("1) Ver catálogo y agregar");
        System.out.println("2) Ver carrito y total");
        System.out.println("3) Quitar producto del carrito");
        System.out.println("4) Actualizar cantidad de un producto");
        System.out.println("5) Configuración de descuentos");
        System.out.println("6) Emitir boleta");
        System.out.println("8) Deshacer última acción");
        System.out.println("9) Rehacer acción deshecha");
        System.out.println("0) Salir");
    }

    private static int leerEntero(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Ingresa un número válido: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static Producto seleccionarProductoDelCatalogo(Scanner sc) {
        if (CATALOGO.isEmpty()) {
            throw new IllegalStateException("El catálogo está vacío.");
        }
        System.out.println("\n--- Catálogo ---");
        for (int i = 0; i < CATALOGO.size(); i++) {
            Producto p = CATALOGO.get(i);
            System.out.printf("%d) %s  $%.2f%n", (i + 1), p.getNombre(), p.getPrecioBase());
        }
        int idx = leerEntero(sc, "Ingresa número de producto: ") - 1;
        if (idx < 0 || idx >= CATALOGO.size()) {
            System.out.println("Índice inválido. Seleccionando el primero por defecto.");
            idx = 0;
        }
        return CATALOGO.get(idx);
    }

    private static Producto seleccionarProductoDelCarrito(Scanner sc) {
        System.out.println("\n--- Carrito ---");
        for (int i = 0; i < CARRITO_PRODUCTOS.size(); i++) {
            Producto p = CARRITO_PRODUCTOS.get(i);
            int cant = CARRITO_CANTIDADES.get(i);
            System.out.printf("%d) %s x%d%n", (i + 1), p.getNombre(), cant);
        }
        int idx = leerEntero(sc, "Ingresa número de ítem: ") - 1;
        if (idx < 0 || idx >= CARRITO_PRODUCTOS.size()) {
            System.out.println("Índice inválido. Seleccionando el primero por defecto.");
            idx = 0;
        }
        return CARRITO_PRODUCTOS.get(idx);
    }

    private static void mostrarCarritoYTotal() {
        if (CARRITO_PRODUCTOS.isEmpty()) {
            System.out.println("Carrito vacío.");
            return;
        }
        System.out.println("\n--- Carrito ---");
        for (int i = 0; i < CARRITO_PRODUCTOS.size(); i++) {
            Producto p = CARRITO_PRODUCTOS.get(i);
            int cant = CARRITO_CANTIDADES.get(i);
            System.out.printf("%d) %s x%d%n", (i + 1), p.getNombre(), cant);
        }
        double total = calcularTotalConDescuentos();
        System.out.printf("TOTAL: $%.2f%n", total);
    }

    private static double calcularTotalConDescuentos() {
        double total = 0.0;
        for (int i = 0; i < CARRITO_PRODUCTOS.size(); i++) {
            Producto p = CARRITO_PRODUCTOS.get(i);
            int cant = CARRITO_CANTIDADES.get(i);
            // Pipeline de Decorator construido por DiscountManager
            Component decorado = DM.aplicarSobre(p);
            total += decorado.precioFinal() * cant;
        }
        return total;
    }

    private static void emitirBoleta() {
        if (CARRITO_PRODUCTOS.isEmpty()) {
            System.out.println("No hay productos en el carrito.");
            return;
        }
        System.out.println("\n===== BOLETA =====");
        double total = 0.0;
        for (int i = 0; i < CARRITO_PRODUCTOS.size(); i++) {
            Producto p = CARRITO_PRODUCTOS.get(i);
            int cant = CARRITO_CANTIDADES.get(i);
            Component decorado = DM.aplicarSobre(p);
            double precioUnitFinal = decorado.precioFinal();
            double subtotal = precioUnitFinal * cant;
            total += subtotal;
            System.out.printf("%-25s x%-3d  $%8.2f  (subtotal: $%8.2f)%n",
                    p.getNombre(), Integer.valueOf(cant), Double.valueOf(precioUnitFinal), Double.valueOf(subtotal));
        }
        System.out.printf("------------------------------%nTOTAL A PAGAR: $%.2f%n", Double.valueOf(total));
        System.out.println("==============================\n");
    }

    private static void menuDescuentos(Scanner sc) {
        int op;
        do {
            System.out.println("\n--- Configuración de Descuentos ---");
            System.out.println("1) Activar/Desactivar 10% global");
            System.out.println("2) Establecer descuento por categoría");
            System.out.println("3) Limpiar configuración de descuentos");
            System.out.println("0) Volver");
            op = leerEntero(sc, "Opción: ");

            switch (op) {
                case 1: {
                    int v = leerEntero(sc, "1=Activar, 0=Desactivar: ");
                    DM.setActivar10Global(v == 1);
                    System.out.println("Actualizado.");
                    break;
                }
                case 2: {
                    System.out.print("Categoría (texto exacto): ");
                    String cat = sc.next();
                    int porc = leerEntero(sc, "Porcentaje entero (ej: 15 = 15%): ");
                    DM.setDescuentoCategoria(cat, porc / 100.0); // tu API espera 0..1
                    System.out.println("Actualizado.");
                    break;
                }
                case 3: {
                    DM.limpiarConfiguracion();
                    System.out.println("Descuentos limpiados.");
                    break;
                }
                case 0: {
                    System.out.println("Volviendo...");
                    break;
                }
                default: {
                    System.out.println("Opción no válida.");
                    break;
                }
            }
        } while (op != 0);
    }

    // -------------------------- Datos de ejemplo --------------------------

    private static void cargarCatalogoEjemplo() {
        if (!CATALOGO.isEmpty()) return;
        // Ajusta al constructor real de tu Producto (id, nombre, categoria, precioBase)
        CATALOGO.add(new Producto(1, "Polera Básica",   "Ropa",  9990.0));
        CATALOGO.add(new Producto(2, "Jean Regular",    "Ropa", 24990.0));
        CATALOGO.add(new Producto(3, "Chaqueta Anime",  "Ropa", 39990.0));
        CATALOGO.add(new Producto(4, "Camisa Pokemon",  "Ropa", 21990.0));
        CATALOGO.add(new Producto(5, "Camiseta de entrenamiento",  "Ropa", 10990.0));
        CATALOGO.add(new Producto(6, "Short Mezclilla",  "Ropa", 29990.0));
        CATALOGO.add(new Producto(7, "Short de tela",  "Ropa", 19990.0));
    }
}