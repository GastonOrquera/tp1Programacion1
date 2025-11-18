package com.example;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;



public class Profesor extends Persona implements MiembroUniversidad {
    private List<Materia> materias = new ArrayList<Materia>();
    private String documento;
    String especialidad;
    int añosExperiencia;
    int materiasAsignadas;
    public Profesor(String nombre, String especialidad, int añosExperiencia, int materiasAsignadas){
        super(nombre);
        this.especialidad = especialidad;
        this.añosExperiencia = añosExperiencia;
        this.materiasAsignadas = materiasAsignadas;
    }

     public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getEspecialidad(){
        return especialidad;
    }
    public void setEspecialidad(String especialidad){
        this.especialidad = especialidad;
    }
    public  int getAñosExperiencia(){
        return añosExperiencia;
    }
    public void setAñosexperiencia(int añosExperiencia){
        this.añosExperiencia = añosExperiencia;
    }
    public int getMateriasAsignadas(){
        return materiasAsignadas;
    }

    public void setMateriasAsignadas(int materiasAsignadas){
        this.materiasAsignadas = materiasAsignadas;
    }

    public void asignarMateria(Materia materia){
        materias.add(materia);
    }

      public List<Materia> getMaterias() {
        return materias;
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Profesor profesor = (Profesor) obj;
        return Objects.equals(documento, profesor.documento);
    }
    
    
    @Override 
    public int hashCode(){
        return Objects.hash(documento);
    }
    @Override
    public String toString(){
        return "Profesor: " + nombre + " | Documento: " + documento;
    }
    @Override
    public String obtenerRol() {
        return "profesor";
    }
    public String obtenerInformacionCompleta() {
        return "especialidad: " + this.especialidad + "añosExperiencia: " + this.añosExperiencia + "materiasAsignadas: " + this.materiasAsignadas;
    }

    
}
