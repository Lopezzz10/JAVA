package com.restaurante;

public class TestRestaurante {
    public static void main(String[] args) {
        Restaurante rest1 = new Restaurante();
        Restaurante rest2 = new Restaurante();

        System.out.println("===== VALORES POR DEFECTO =====");
        System.out.println("Restaurante 1:");
        System.out.println("Nombre: " + rest1.nombre);
        System.out.println("Direccion: " + rest1.direccion);
        System.out.println("Calificacion: " + rest1.calificacion);

        System.out.println("\nRestaurante 2:");
        System.out.println("Nombre: " + rest2.nombre);
        System.out.println("Direccion: " + rest2.direccion);
        System.out.println("Calificacion: " + rest2.calificacion);

        rest1.nombre = "La Parrilla del Chef";
        rest1.direccion = "Av. Amazonas y Naciones Unidas, Quito";
        rest1.calificacion = 4.5f;

        rest2.nombre = "Mariscos El Puerto";
        rest2.direccion = "Malecon 2000, Guayaquil";
        rest2.calificacion = 4.8f;

        System.out.println("\n===== VALORES MODIFICADOS =====");
        System.out.println("Restaurante 1:");
        System.out.println("Nombre: " + rest1.nombre);
        System.out.println("Direccion: " + rest1.direccion);
        System.out.println("Calificacion: " + rest1.calificacion);

        System.out.println("\nRestaurante 2:");
        System.out.println("Nombre: " + rest2.nombre);
        System.out.println("Direccion: " + rest2.direccion);
        System.out.println("Calificacion: " + rest2.calificacion);
    }
}