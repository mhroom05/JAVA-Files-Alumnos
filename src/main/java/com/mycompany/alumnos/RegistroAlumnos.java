package com.mycompany.alumnos;

/**
 *
 * @author Abril
 */
import java.io.*;
import java.util.*;

public class RegistroAlumnos {

    private static final String ARCHIVO = "registro.txt";
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> agregarAlumno();
                case 2 -> mostrarAlumnos();
                case 3 -> eliminarAlumno();
                case 4 -> buscarAlumno();
                case 5 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion no válida");
            }

        } while (opcion != 5);
    }

    // ================= MENU =================
    private static void mostrarMenu() {
        System.out.println("\n--- REGISTRO DE ALUMNOS ---");
        System.out.println("1. Agregar alumno");
        System.out.println("2. Mostrar alumnos");
        System.out.println("3. Eliminar alumno");
        System.out.println("4. Buscar alumno por DNI");
        System.out.println("5. Salir");
        System.out.print("Elige una opcion: ");
    }

    // ================= AGREGAR =================
    private static void agregarAlumno() {
        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Apellido: ");
            String apellido = sc.nextLine();

            System.out.print("Edad: ");
            int edad = sc.nextInt();
            sc.nextLine();

            System.out.print("Curso: ");
            String curso = sc.nextLine();

            System.out.print("DNI: ");
            String dni = sc.nextLine();

            // comprobar duplicado
            if (existeDni(dni)) {
                System.out.println("Ya existe un alumno con ese DNI.");
                return;
            }

            Alumno alumno = new Alumno(nombre, apellido, edad, curso, dni);

            BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO, true));
            bw.write(alumno.toString());
            bw.newLine();
            bw.close();

            System.out.println("Alumno agregado.");

        } catch (IOException e) {
            System.out.println("Error al escribir el archivo.");
        }
    }

    // ================= MOSTRAR =================
    private static void mostrarAlumnos() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;

            System.out.println("\n--- LISTA DE ALUMNOS ---");

            while ((linea = br.readLine()) != null) {
                Alumno a = Alumno.fromString(linea);
                System.out.println(a.mostrar());
            }

        } catch (FileNotFoundException e) {
            System.out.println("No hay alumnos registrados.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
        }
    }

    // ================= ELIMINAR =================
    private static void eliminarAlumno() {
        System.out.print("Introduce el DNI a eliminar: ");
        String dni = sc.nextLine();

        File archivo = new File(ARCHIVO);
        File temp = new File("temp.txt");

        boolean eliminado = false;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo));
             BufferedWriter bw = new BufferedWriter(new FileWriter(temp))) {

            String linea;

            while ((linea = br.readLine()) != null) {
                Alumno a = Alumno.fromString(linea);

                if (!a.getDni().equals(dni)) {
                    bw.write(linea);
                    bw.newLine();
                } else {
                    eliminado = true;
                }
            }

        } catch (IOException e) {
            System.out.println("Error al eliminar.");
            return;
        }

        archivo.delete();
        temp.renameTo(archivo);

        if (eliminado) {
            System.out.println("Alumno eliminado.");
        } else {
            System.out.println("No se encontro ese DNI.");
        }
    }

    // ================= BUSCAR =================
    private static void buscarAlumno() {
        System.out.print("Introduce el DNI a buscar: ");
        String dni = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            boolean encontrado = false;

            while ((linea = br.readLine()) != null) {
                Alumno a = Alumno.fromString(linea);

                if (a.getDni().equals(dni)) {
                    System.out.println("Alumno encontrado:");
                    System.out.println(a.mostrar());
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                System.out.println("Alumno no encontrado.");
            }

        } catch (IOException e) {
            System.out.println("Error al buscar.");
        }
    }

    // ================= VALIDAR DNI =================
    private static boolean existeDni(String dni) {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                Alumno a = Alumno.fromString(linea);
                if (a.getDni().equals(dni)) {
                    return true;
                }
            }

        } catch (IOException ignored) {
        }
        return false;
    }
}
