package com.example;

public class Persona {
    String nombre;
    String apellido;
    int edad;
    String documento; 
    
    public Persona(String nombre, String apellido, int edad, String documento){ ;
    this.nombre = nombre; 
    this. apellido = apellido;
    this.edad = edad;
    this.documento = documento;
    }
    
    public Persona(String nombre){
        this.nombre = nombre;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getApellido(){
        return apellido;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    public String getDocumento(){
        return documento;
    }
    public void setDocumento(String documento){
        this.documento = documento;
    }
    public int getEdad(){
        return edad;
    }

    public void setEdad(int edad){
        this.edad = edad;
    }

    public String obtenerRol() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerRol'");
    }

    public String obtenerInformacionCompleta() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerInformacionCompleta'");
    }

}

