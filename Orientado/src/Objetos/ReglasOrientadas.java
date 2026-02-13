package Objetos;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class ReglasOrientadas {

    private static final Scanner entrada = new Scanner(System.in);
    private static final Protectora miProtectora = new Protectora();

    public static void main(String[] args) {
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();
            opcion = leerOpcion();
            ejecutarOpcion(opcion);
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ PROTECTORA ---");
        System.out.println("1. Registrar Animal");
        System.out.println("2. Ver Inventario");
        System.out.println("3. Limpiar Instalaciones");
        System.out.println("0. Salir");
        System.out.print("Seleccione: ");
    }

    private static int leerOpcion() {
        try {
            return Integer.parseInt(entrada.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> registrarNuevoAnimal();
            case 2 -> miProtectora.mostrarInventario();
            case 3 -> miProtectora.limpiarInstalaciones();
            case 0 -> System.out.println("Cerrando sistema...");
            default -> System.out.println("Opcíon inválida.");
        }
    }

    private static void registrarNuevoAnimal() {
        System.out.print("Nombre: ");
        String nombre = entrada.nextLine();
        System.out.print("Especie: ");
        String especie = entrada.nextLine();
        
        try {
            miProtectora.registrarEntrada(new Animal(nombre, especie));
            System.out.println("Animal registrado con éxito.");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}

class Animal {
    private final String nombre;
    private final String especie;

    public Animal(String nombre, String especie) {
        this.nombre = nombre;
        this.especie = especie;
    }


    public String obtenerResumen() {
        return "ID: " + nombre + " | Tipo: " + especie;
    }
}

class Protectora {

    private final List<Animal> listaAnimales = new ArrayList<>();


    public void registrarEntrada(Animal animal) {
        validarSiEsNulo(animal);
        listaAnimales.add(animal);
    }


    public void mostrarInventario() {
        if (listaAnimales.isEmpty()) {
            System.out.println("Refugio vacío.");
            return;
        }
        listaAnimales.forEach(a -> System.out.println(a.obtenerResumen()));
    }


    public void limpiarInstalaciones() {
        System.out.println("Estado: Instalaciones desinfectadas correctamente.");
    }


    private void validarSiEsNulo(Animal animal) {
        if (animal == null) {
            throw new IllegalArgumentException("El objeto animal no puede ser nulo.");
        }
    }

    public int totalAnimales() {
        return listaAnimales.size();
    }


    public void vaciarRefugio() {
        listaAnimales.clear();
        System.out.println("Refugio vaciado.");
    }
}