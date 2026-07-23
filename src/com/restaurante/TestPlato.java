package com.restaurante;

public class TestPlato {
    public static void main(String[] args) {
        Plato platoA = new Plato();
        Plato platoB = new Plato();
        Plato platoC = new Plato();

        System.out.println("===== VALORES POR DEFECTO =====");
        System.out.println("Plato A:");
        System.out.println("Nombre: " + platoA.nombre);
        System.out.println("Tipo: " + platoA.tipo);
        System.out.println("Precio: " + platoA.precio);
        System.out.println("Disponible: " + platoA.disponible);

        System.out.println("\nPlato B:");
        System.out.println("Nombre: " + platoB.nombre);
        System.out.println("Tipo: " + platoB.tipo);
        System.out.println("Precio: " + platoB.precio);
        System.out.println("Disponible: " + platoB.disponible);

        System.out.println("\nPlato C:");
        System.out.println("Nombre: " + platoC.nombre);
        System.out.println("Tipo: " + platoC.tipo);
        System.out.println("Precio: " + platoC.precio);
        System.out.println("Disponible: " + platoC.disponible);

        platoA.nombre = "Ceviche de Camaron";
        platoA.tipo = "Entrada";
        platoA.precio = 8.50f;
        platoA.disponible = true;

        platoB.nombre = "Seco de Pollo";
        platoB.tipo = "Plato Fuerte";
        platoB.precio = 6.75f;
        platoB.disponible = true;

        platoC.nombre = "Tres Leches";
        platoC.tipo = "Postre";
        platoC.precio = 3.25f;
        platoC.disponible = false;

        System.out.println("\n===== VALORES MODIFICADOS =====");
        System.out.println("Plato A:");
        System.out.println("Nombre: " + platoA.nombre);
        System.out.println("Tipo: " + platoA.tipo);
        System.out.println("Precio: " + platoA.precio);
        System.out.println("Disponible: " + platoA.disponible);

        System.out.println("\nPlato B:");
        System.out.println("Nombre: " + platoB.nombre);
        System.out.println("Tipo: " + platoB.tipo);
        System.out.println("Precio: " + platoB.precio);
        System.out.println("Disponible: " + platoB.disponible);

        System.out.println("\nPlato C:");
        System.out.println("Nombre: " + platoC.nombre);
        System.out.println("Tipo: " + platoC.tipo);
        System.out.println("Precio: " + platoC.precio);
        System.out.println("Disponible: " + platoC.disponible);
    }
}