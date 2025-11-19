package com.example;

import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Crear universidad
        Universidad universidad = new Universidad("Universidad Nacional de San Luis");

        // Crear carrera
        Carrera sistemas = new Carrera("Ingeniería en Sistemas", "SIS001");

        // Crear miembros
        Estudiante estudiante = new Estudiante("Lucía", "Pérez", 20, 8.5, sistemas);
        estudiante.setDocumento("123");

        Profesor profesor = new Profesor("Carlos", "Gómez", 45, "456", "Programación", 15);

        Personal personal = new Personal("María", "Suárez", 38, "Administración", "Secretaria", new Date());
        personal.setDocumento("789");

        // Agregar miembros a la universidad
        universidad.agregarMiembro(estudiante);
        universidad.agregarMiembro(profesor);
        universidad.agregarMiembro(personal);

        System.out.println("\n--- Listado completo de miembros (polimorfismo) ---");
        universidad.listarMiembros();

        System.out.println("\n--- Búsqueda por rol: Profesor ---");
        List<MiembroUniversidad> profesores = universidad.buscarPorRol("Profesor");
        for (MiembroUniversidad m : profesores) {
            System.out.println(m.obtenerInformacionCompleta());
        }

        System.out.println("\n--- Búsqueda por documento: 123 ---");
        MiembroUniversidad buscado = universidad.buscarPorDocumento("123");
        if (buscado != null) {
            System.out.println("Encontrado: " + buscado.obtenerRol() + " - " + buscado.obtenerInformacionCompleta());
        } else {
            System.out.println("No se encontró ningún miembro con ese documento.");
        }

        System.out.println("\n--- Comportamiento específico según clase ---");
        for (MiembroUniversidad miembro : universidad.getMiembros()) {
            System.out.println("Rol: " + miembro.obtenerRol());
            if (miembro instanceof Estudiante) {
                Estudiante e = (Estudiante) miembro;
                System.out.println("Promedio del estudiante: " + e.getPromedio());
            } else if (miembro instanceof Profesor) {
                Profesor p = (Profesor) miembro;
                System.out.println("Especialidad del profesor: " + p.getEspecialidad());
            } else if (miembro instanceof Personal) {
                Personal per = (Personal) miembro;
                System.out.println("Departamento del personal: " + per.getDepartamento());
            }
            System.out.println();
        }
    }

}