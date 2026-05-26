package com.agenda;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class AddressBook {
    private HashMap<String, String> contactos;
    private String archivo;

    public AddressBook(String archivo) {
        this.contactos = new HashMap<>();
        this.archivo = archivo;
    }

    public void load() {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 2) {
                    String numero = partes[0].trim();
                    String nombre = partes[1].trim();
                    contactos.put(numero, nombre);
                }
            }
            System.out.println("Contactos cargados correctamente.");
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado. Se creará uno nuevo al guardar.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (Map.Entry<String, String> entry : contactos.entrySet()) {
                bw.write(entry.getKey() + "," + entry.getValue());
                bw.newLine();
            }
            System.out.println("Contactos guardados correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    public void list() {
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos en la agenda.");
            return;
        }
        System.out.println("\n--- Contactos ---");
        for (Map.Entry<String, String> entry : contactos.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println("-----------------\n");
    }

    public void create(String numero, String nombre) {
        if (numero == null || numero.trim().isEmpty() || nombre == null || nombre.trim().isEmpty()) {
            System.out.println("Número y nombre no pueden estar vacíos.");
            return;
        }
        if (contactos.containsKey(numero)) {
            System.out.println("Ya existe un contacto con el número " + numero);
            return;
        }
        contactos.put(numero, nombre);
        System.out.println("Contacto agregado: " + numero + " -> " + nombre);
    }

    public void delete(String numero) {
        if (contactos.containsKey(numero)) {
            String eliminado = contactos.remove(numero);
            System.out.println("Contacto eliminado: " + eliminado + " (" + numero + ")");
        } else {
            System.out.println("No se encontró un contacto con el número " + numero);
        }
    }
}
