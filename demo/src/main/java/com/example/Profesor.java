package com.example;

import java.util.ArrayList;
import java.util.List;

public class Profesor extends Persona implements MiembroUniversidad {

    private String especialidad;
    private int añosExperiencia;
    private List<Materia> materiasAsignadas;

    public Profesor(String nombre, String apellido, int edad, String documento,
            String especialidad, int añosExperiencia) {
        super(nombre, apellido, edad, documento);
        this.especialidad = especialidad;
        this.añosExperiencia = añosExperiencia;
        this.materiasAsignadas = new ArrayList<>();
    }

    // Getters y Setters
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getAñosExperiencia() {
        return añosExperiencia;
    }

    public void setAñosExperiencia(int añosExperiencia) {
        this.añosExperiencia = añosExperiencia;
    }

    public List<Materia> getMateriasAsignadas() {
        return materiasAsignadas;
    }

    public void setMateriasAsignadas(List<Materia> materiasAsignadas) {
        this.materiasAsignadas = materiasAsignadas;
    }

    // Método para asignar una materia
    public void asignarMateria(Materia materia) {
        materiasAsignadas.add(materia);
        System.out.println("Materia asignada: " + materia.getNombre());
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Especialidad: " + especialidad +
                ", Años de experiencia: " + añosExperiencia +
                ", Materias asignadas: " + materiasAsignadas.size();
    }

    @Override
    public String obtenerRol() {
        return "Profesor";
    }

    @Override
    public String obtenerInformacionCompleta() {
        return toString();
    }

}
