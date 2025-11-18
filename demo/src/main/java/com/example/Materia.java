package com.example;

public class Materia {
    private String nombre;
    private String codigo;
    private double calificacion;
    private Profesor profesor;

    public Materia(String nombre, String codigo, double calificacion) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.calificacion = calificacion;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo){
        this.codigo = codigo;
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
    public void setProfesor(Profesor profesor){
        this.profesor = profesor;
    }
    @Override 
    public String toString(){
        return "Profesor: " + nombre;
    }
    


    }




