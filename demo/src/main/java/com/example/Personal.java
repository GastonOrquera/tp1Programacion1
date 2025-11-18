package com.example;

public class Personal extends Persona implements MiembroUniversidad {
    String departamento;
    String puesto;
    String fechaIngreso;

    public Personal(String nombre, String departamento, String puesto, String fechaIngreso){
        super(nombre);
        this.departamento = departamento;
        this.puesto = puesto;
        this.fechaIngreso = fechaIngreso;
    }

    public String getDepartamento(){
        return departamento;
    }

    public void setDepartamento(String departamento){
        this.departamento = departamento;
    }

    public String getPuesto(){
        return puesto;
    }

    public void setPuesto(String puesto){
        this.puesto = puesto;
    }

    public String getFechaIngreso(){
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso){
        this.fechaIngreso = fechaIngreso;
    }
     @Override
    public String obtenerRol() {
        return "personal";
    }
    public String obtenerInformacionCompleta() {
        return "departamento: " + this.departamento + "puesto: " + this.puesto + "fechaIngreso: " + this.fechaIngreso;
    }

}
