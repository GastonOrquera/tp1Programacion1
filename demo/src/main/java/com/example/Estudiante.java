package com.example;

import java.util.ArrayList;
import java.util.List;

public class Estudiante extends Persona implements MiembroUniversidad {
    private double promedio;
    private Carrera carrera;
    public List<Materia> materias;

    public Estudiante(String nombre, String apellido, int edad, double promedio, Carrera carrera) {
        super(nombre, apellido, edad);
        this.promedio = promedio;
        this.carrera = carrera;
        this.materias = new ArrayList<>();
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
        if (promedio >= 1 || promedio <= 5) {
            System.out.println("El promedio no es valido");
        } else if (promedio > 10) {
            System.out.println("El promedio tiene que ser menor/igual a 10.");
        } else {
            System.out.println("El promedio es valido");
        }
    }

    // ✅ Método recursivo para calcular la suma de calificaciones
    public static double calcularPromedioRecursivo(Materia[] materias, int indice) {
        if (materias == null || materias.length == 0)
            return 0.0;
        if (indice == materias.length - 1) {
            return materias[indice].getCalificacion();
        }
        return materias[indice].getCalificacion() + calcularPromedioRecursivo(materias, indice + 1);
    }

    // ✅ Método auxiliar para obtener el promedio
    public static double promedioRecursivo(Materia[] materias) {
        double suma = calcularPromedioRecursivo(materias, 0);
        return materias.length > 0 ? suma / materias.length : 0.0;
    }

    // ✅ Versión iterativa
    public double calcularPromedioIterativo() {
        if (materias == null || materias.isEmpty())
            return 0.0;

        double suma = 0.0;
        for (Materia m : materias) {
            suma += m.getCalificacion();
        }
        return suma / materias.size();
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Promedio: " + promedio +
                (carrera != null ? ", Carrera: " + carrera.getNombre() : "");
    }

    @Override
    public String obtenerRol() {
        return "Estudiante";
    }

    @Override
    public String obtenerInformacionCompleta() {
        return toString(); // Usa el toString() ya implementado
    }

    public Carrera getCarrera() {
        return carrera;
    }

}
