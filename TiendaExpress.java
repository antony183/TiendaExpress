/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.tiendaexpress;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Clase Producto para guardar nombre y precio
class Producto {
    String nombre;
    double precio;

    Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
}

public class TiendaExpress {

    public static void main(String[] args) {
        TiendaExpress.comenzar(); // El main orquestador
    }

    // Muestra el menú principal
    static void mostrarMenu() {
        System.out.println("\n==== TIENDA EXPRESS ====");
        System.out.println("1. Agregar producto");
        System.out.println("2. Pagar");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    // Lee la opción ingresada por teclado
    static int leerOpcion(Scanner sc) {
        int opcion;
        try {
            opcion = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            opcion = -1; // opción inválida
        }
        return opcion;
    }

    // Agrega un producto al carrito (solo precio, nombre automático)
    static void agregarProducto(List<Producto> carrito, Producto p) {
        carrito.add(p);
        System.out.println("Producto agregado: " + p.nombre + " - $" + p.precio);
    }

    // Calcula el total con impuestos
    static double total(double base, double imp) {
        return base + (base * imp);
    }

    // Confirma la compra validando correo
    static void confirmarCompra(String correo, double total) {
        if (correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            System.out.println("\n==== REPORTE DE COMPRA ====");
            System.out.println("Correo del cliente: " + correo);
            System.out.printf("Total a pagar: $%.2f\n", total);
            System.out.println("Compra realizada con exito. Gracias por preferirnos");
        } else {
            System.out.println("Correo invalido. No se pudo procesar la compra.");
        }
    }

    // Realiza el pago de todos los productos en el carrito
     static void pagar(List<Producto> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("Su carrito esta vacio. Agregue productos.");
            return;
        }

        double suma = 0;
        System.out.println("\nProductos en el carrito:");
        for (Producto p : carrito) {
            System.out.println("- " + p.nombre + " $" + p.precio);
            suma += p.precio;
        }

        double totalConImpuesto = total(suma, 0.15);
        System.out.printf("Subtotal: $%.2f\n", suma);
        System.out.printf("IVA (15%%): $%.2f\n", suma * 0.15);
        System.out.printf("Total a pagar: $%.2f\n", totalConImpuesto);

        System.out.print("Ingrese su correo para confirmar la compra: ");
        String correo = sc.nextLine();

        confirmarCompra(correo, totalConImpuesto);

        carrito.clear();
    }

    // Inicia la tienda (Orquestador)
    static void comenzar() {
        Scanner sc = new Scanner(System.in);
        List<Producto> carrito = new ArrayList<>();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre del producto: ");
                    String nombre = sc.nextLine();

                    double precio = 0;
                    boolean valido = false;
                    while (!valido) {
                        System.out.print("Ingrese precio del producto: ");
                        try {
                            precio = Double.parseDouble(sc.nextLine());
                            if (precio > 0) {
                                valido = true;
                            } else {
                                System.out.println("El precio debe ser mayor a 0.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("El precio debe ser numerico.");
                        }
                    }

                    Producto p = new Producto(nombre, precio);
                    agregarProducto(carrito, p);
                    break;

                case 2:
                    pagar(carrito, sc);
                    break;

                case 3:
                    System.out.println("Gracias por visitar Tienda Express.");
                    break;

                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
            }
        } while (opcion != 3);

        sc.close();
    }
}
