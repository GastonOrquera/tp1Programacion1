package com.example;


public class MiembroUniversidad {
    private String nombre;
    private String idMiembro;
    private String rol;
    String obtenerRol() {
        return null;
    }
    String obtenerInformacionCompleta() {
        return null;
    }

    
    public MiembroUniversidad(String nombre, String idMiembro, String rol) {
        this.nombre = nombre;
        this.idMiembro = idMiembro;
        this.rol = rol;
    }
    public String getNombre(){
        return nombre;
    }
    public String getIdMiembro(){
        return idMiembro;
    }
    public String getRol(){
        return rol;
    }
    
}