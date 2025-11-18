package com.example;

public class Estudiante extends Persona implements MiembroUniversidad{
    String carrera;
    float promedio;
    String materias;

    public Estudiante(String nombre, String carrera, String materias, float promedio){
        super(nombre);
        this.carrera = carrera;
        this.promedio = promedio;
        this.materias = materias;
    }

    @Override
    public String obtenerRol(){
        return "Estudiante";
    }
    @Override
    public String obtenerInformacionCompleta() {
        return "carrera: " + this.carrera + "materias: " + this.materias + "promedio: " + this.promedio;
    }
    
    
    
}
