package model;

public class Conductor {

//Atributos
    private String rut;
    private String nombre;

//Constructor
    public Conductor(String rut, String nombre) {
        this.rut = rut;
        this.nombre = nombre;

    }
//Getters & Setters
    public String getRut() {
        return rut;
    }
    public void setRut(String rut) {
        this.rut = rut;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    @Override

    public String toString() {
        return "Conductor " + nombre +" | " + "RUN " + rut;
    }
}