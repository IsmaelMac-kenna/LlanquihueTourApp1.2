package model;


public class Vehiculo {

//Atributos
    private String patente;
    private String tipo;
    private Conductor conductor;

//Constructor
    public Vehiculo(String patente, String tipo, Conductor conductor) {
        this.patente = patente;
        this.tipo = tipo;
        this.conductor = conductor;
    }

//Getters & Setters

    public String getPatente() {
        return patente;
    }
    public void setPatente(String patente) {
        this.patente = patente;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public Conductor getConductor() {
        return conductor;
    }
    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }

    @Override

    public String toString() {
        return " | " + conductor.toString() + " | Vehiculo " + patente + " | " + "tipo " + tipo + " | " ;
    }
}