package com.agenda;

import java.util.Scanner;

public class Main {
    private static final String ARCHIVO = "datos/contactos.csv";

    public static void main(String[] args) {
        AddressBook agenda = new AddressBook(ARCHIVO);
        agenda.load();

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("=== MENÚ AGENDA TELEFÓNICA ===");
            System.out.println("1. Listar contactos");
            System.out.println("2. Crear contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Guardar y salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    agenda.list();
                    break;
                case 2:
                    System.out.print("Ingrese número telefónico: ");
                    String numero = scanner.nextLine();
                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();
                    agenda.create(numero, nombre);
                    break;
                case 3:
                    System.out.print("Ingrese número telefónico a eliminar: ");
                    String numEliminar = scanner.nextLine();
                    agenda.delete(numEliminar);
                    break;
                case 4:
                    agenda.save();
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 4);

        scanner.close();
    }
}