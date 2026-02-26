package com.mycompany.alumnos;

/**
 *
 * @author Abril
 */

import java.io.Serializable;

public class Alumno implements Serializable {
    private String nombre;
    private String apellido;
    private int edad;
    private String curso;
    private String dni;

    public Alumno(String nombre, String apellido, int edad, String curso, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.curso = curso;
        this.dni = dni;
    }

    public String getDni() {
        return dni;
    }

    @Override
    public String toString() {
        return nombre + ";" + apellido + ";" + edad + ";" + curso + ";" + dni;
    }

    public static Alumno fromString(String linea) {
        String[] partes = linea.split(";");
        return new Alumno(
                partes[0],
                partes[1],
                Integer.parseInt(partes[2]),
                partes[3],
                partes[4]
        );
    }

    public String mostrar() {
        return "Nombre: " + nombre +
                ", Apellido: " + apellido +
                ", Edad: " + edad +
                ", Curso: " + curso +
                ", DNI: " + dni;
    }
}
