package app;

import service.AdministradorFlota;
import java.sql.SQLOutput;



public class Main {

    public static void main(String[] args) {

        AdministradorFlota gestor = new AdministradorFlota();

        System.out.println(" * * * SISTEMA ADMINISTRACIÓN LOGÍSTICA LLANQUIHUE TOUR * * * ");

//CARGA DE DATOS DELDE EL ARCHIVO .TXT
        gestor.CargarDatos("flota.txt");

//MOSTRAMOS LISTADO COMPLETO POR CONSOLA
        System.out.println("LISTA COMPLETA DE LA FLOTA");
        gestor.mostrarFlota();

//APLICAMOS FILTRO DE BUSQUEDA
        gestor.buscarPorTipo("Camion");
    }
}