package com.example;

import java.util.Date;

public class Personal extends Persona implements MiembroUniversidad {
    private String departamento;
    private String puesto;
    private Date fechaIngreso;

    public Personal(String nombre, String apellido, int edad, String departamento, String puesto, Date fechaIngreso) {
        super(nombre, apellido, edad);
        this.departamento = departamento;
        this.puesto = puesto;
        this.fechaIngreso = fechaIngreso;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Departamento: " + departamento +
                ", Puesto: " + puesto +
                ", Fecha de ingreso: " + fechaIngreso;
    }

    @Override
    public String obtenerRol() {
        return "Personal";
    }

    @Override
    public String obtenerInformacionCompleta() {
        return toString();
    }

}
