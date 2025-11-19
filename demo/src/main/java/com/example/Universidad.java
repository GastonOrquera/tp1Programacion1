package com.example;

import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private List<MiembroUniversidad> miembros;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.miembros = new ArrayList<>();
    }

    // Método para agregar un miembro
    public void agregarMiembro(MiembroUniversidad miembro) {
        miembros.add(miembro);
        System.out.println("Miembro agregado: " + miembro.obtenerRol() + " - " + miembro.obtenerInformacionCompleta());
    }

    // Listar todos los miembros
    public void listarMiembros() {
        System.out.println("Miembros de la universidad:");
        for (MiembroUniversidad m : miembros) {
            System.out.println(m.obtenerRol() + ": " + m.obtenerInformacionCompleta());
        }
    }

    // Buscar miembros por rol
    public List<MiembroUniversidad> buscarPorRol(String rol) {
        List<MiembroUniversidad> resultado = new ArrayList<>();
        for (MiembroUniversidad m : miembros) {
            if (m.obtenerRol().equalsIgnoreCase(rol)) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    // Buscar miembro por documento (si es una Persona)
    public MiembroUniversidad buscarPorDocumento(String documento) {
        for (MiembroUniversidad m : miembros) {
            if (m instanceof Persona) {
                Persona p = (Persona) m;
                if (p.getDocumento() != null && p.getDocumento().equalsIgnoreCase(documento)) {
                    return m;
                }
            }
        }
        return null;
    }

    public String getNombre() {
        return nombre;
    }

    public List<MiembroUniversidad> getMiembros() {
        return miembros;
    }

    // Método recursivo
    public static int contarEstudiantesRecursivo(Estudiante[] estudiantes, String carrera, int indice) {
        if (estudiantes == null || indice >= estudiantes.length)
            return 0;

        int cuenta = 0;
        if (estudiantes[indice].getCarrera() != null &&
                estudiantes[indice].getCarrera().getNombre().equalsIgnoreCase(carrera)) {
            cuenta = 1;
        }

        return cuenta + contarEstudiantesRecursivo(estudiantes, carrera, indice + 1);
    }

    // Método iterativo equivalente
    public static int contarEstudiantesIterativo(Estudiante[] estudiantes, String carrera) {
        if (estudiantes == null)
            return 0;

        int cuenta = 0;
        for (Estudiante e : estudiantes) {
            if (e.getCarrera() != null &&
                    e.getCarrera().getNombre().equalsIgnoreCase(carrera)) {
                cuenta++;
            }
        }
        return cuenta;
    }

    public static Estudiante buscarEstudianteRecursivo(Estudiante[] estudiantes, String documento, int indice) {
        if (estudiantes == null || indice >= estudiantes.length)
            return null;

        Estudiante actual = estudiantes[indice];
        if (actual.getDocumento() != null && actual.getDocumento().equalsIgnoreCase(documento)) {
            return actual;
        }

        return buscarEstudianteRecursivo(estudiantes, documento, indice + 1);
    }

    public static Estudiante buscarEstudianteIterativo(Estudiante[] estudiantes, String documento) {
        if (estudiantes == null)
            return null;

        for (Estudiante e : estudiantes) {
            if (e.getDocumento() != null && e.getDocumento().equalsIgnoreCase(documento)) {
                return e;
            }
        }

        return null;
    }

    public static int busquedaBinariaEstudiantes(Estudiante[] estudiantes, String apellido) {
        // Asegurarse de que el arreglo esté ordenado por apellido
        ordenarEstudiantesPorApellido(estudiantes);

        int izquierda = 0;
        int derecha = estudiantes.length - 1;

        while (izquierda <= derecha) {
            int medio = (izquierda + derecha) / 2;
            String apellidoActual = estudiantes[medio].getApellido();

            int comparacion = apellidoActual.compareToIgnoreCase(apellido);

            if (comparacion == 0) {
                return medio; // Encontrado
            } else if (comparacion < 0) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }

        return -1; // No encontrado
    }

    public static Estudiante[] ordenarEstudiantesPorApellido(Estudiante[] estudiantes) {
        int n = estudiantes.length;

        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < n; j++) {
                if (estudiantes[j].getApellido().compareToIgnoreCase(estudiantes[indiceMinimo].getApellido()) < 0) {
                    indiceMinimo = j;
                }
            }
            if (indiceMinimo != i) {
                Estudiante temp = estudiantes[i];
                estudiantes[i] = estudiantes[indiceMinimo];
                estudiantes[indiceMinimo] = temp;
            }
        }

        return estudiantes;
    }

}