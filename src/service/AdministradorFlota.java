package service;


import model.Conductor;
import model.Vehiculo;
import util.LlanquihueTourException;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class AdministradorFlota {
    private ArrayList<Vehiculo> flota = new ArrayList<>();

    public void CargarDatos(String rutaArchivo) {
        File archivo = new File(rutaArchivo);

        // Usamos try-with-resources para asegurar el cierre automático del Scanner
        try (Scanner lector = new Scanner(archivo)) {
            int numeroLinea = 0;

            while (lector.hasNextLine()) {
                numeroLinea++;//Hacemos un contaador para el uso de la EXCEPTION
                String linea = lector.nextLine();

                if (linea.trim().isEmpty()) {// Saltamos líneas vacías si las hay
                    continue;
                }

                String[] datos = linea.split(";");
                if (datos.length != 4) {// Validación del formato: Si faltan o sobran datos, disparamos nuestra excepción
                    throw new LlanquihueTourException("Formato inválido en la línea " + numeroLinea + ": '" + linea + "'. Se esperaban 4 campos separados por ';'.");
                }

                // Si es valido, creamos los objetos
                Conductor c = new Conductor(datos[0], datos[1]);
                Vehiculo v = new Vehiculo(datos[2], datos[3], c);
                flota.add(v);
            }

            System.out.println(">> Carga de datos finalizada con éxito. Registros cargados: " + flota.size());

        } catch (FileNotFoundException e) {// Capturamos el error del sistema operativo y lo envolvemos en nuestra excepción personalizada
            try {
                throw new LlanquihueTourException("No se pudo encontrar el archivo de la flota: " + rutaArchivo, e);
            } catch (LlanquihueTourException ex) {
                System.out.println("ERROR CRÍTICO: " + ex.getMessage());
            }
        } catch (LlanquihueTourException e) {

            System.out.println("ERROR DE VALIDACIÓN: " + e.getMessage());// para cuando no encuentre el archivo o documento
        }
    }

    public void mostrarFlota() {
        if (flota.isEmpty()) {
            System.out.println("La flota se encuentra vacía.");
        } else {
            flota.forEach(System.out::println);
        }
    }

    public void buscarPorTipo(String tipo) {
        System.out.println("***** Resultado para TIPO: " + tipo + " *****");
        boolean encontrado = false;
        for (Vehiculo v : flota) {
            if (v.getTipo().equalsIgnoreCase(tipo)) {
                System.out.println(v);
                encontrado = true;
            }
        }
        if (!encontrado) {//si no encuentra vehiculos del "tipo" muestra en consola
            System.out.println("No se encontraron vehículos del tipo: " + tipo);
        }
    }
}
