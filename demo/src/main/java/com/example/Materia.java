package com.example;

public class Materia {
    private String nombre;
    private String codigo;
    private double calificacion;
    private Profesor profesor; // Nuevo atributo

    public Materia(String nombre, String codigo, double calificacion) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.calificacion = calificacion;
    }

    public Materia(String nombre, String codigo, double calificacion, Profesor profesor) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.calificacion = calificacion;
        this.profesor = profesor;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    @Override
    public String toString() {
        return "Materia: " + nombre +
                ", Código: " + codigo +
                ", Calificación: " + calificacion +
                (profesor != null ? ", Profesor: " + profesor.getNombre() + " " + profesor.getApellido() : "");
    }
}