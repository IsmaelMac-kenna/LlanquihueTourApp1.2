# Sistema de Administración Logística – Llanquihue Tour

## 1. Descripción del Proyecto
Este proyecto consiste en un módulo automatizado para la gestión logística de la flota vehicular y sus conductores 
para la agencia de turismo **Llanquihue Tour**. El sistema permite cargar dinámicamente datos estructurados 
desde un archivo de texto externo (`flota.txt`), almacenarlos en memoria y realizar búsquedas o filtros en 
vivo mediante consola, implementando validaciones robustas y manejo de excepciones mediante bloques `try-catch`.

## 2. Paquetes Utilizados y Clases Implementadas
El proyecto está estructurado de manera modular en los siguientes paquetes funcionales:

*app*: Contiene la clase `Main.java`, que actúa como el punto de entrada principal y orquesta el flujo de ejecución de la aplicación.
*model*: Contiene las clases de dominio que modelan el negocio:
    *   `Conductor.java`: Define los datos del chofer (RUT y Nombre).
    *   `Vehiculo.java`: Define los datos del vehículo (Patente, Tipo) e implementa la composición al contener un objeto `Conductor`.
*service*: Contiene la lógica de negocio en la clase `AdministradorFlota.java`, responsable de inicializar las colecciones (`ArrayList`), 
leer el archivo con `Scanner` y aplicar los filtros automatizados.
*util*: Contiene la clase `LlanquihueTourException.java`, una excepción personalizada diseñada para capturar y notificar de manera clara 
cualquier error en el formato del archivo de entrada.

---

## 3. Instrucciones de Uso

Para ejecutar y probar correctamente la aplicación desde tu entorno de desarrollo (IntelliJ IDEA), sigue estos pasos:

1.  **Preparar el archivo de datos:** Asegúrate de que exista un archivo de texto llamado `flota.txt` ubicado en la **raíz del proyecto** 
(fuera de la carpeta `src`). El archivo debe usar punto y coma (`;`) como separador y contener registros con la siguiente estructura:

Archivo.txt
    12345678-9;Juan Pérez;AB-CD-12;Camion
    19876543-2;María González;XY-ZW-34;Bus
   
2.  **Abrir la Clase Principal:** Dirígete al paquete `app` y abre el archivo `Main.java`.
3.  **Ejecutar el programa:** Haz clic derecho sobre el editor del archivo `Main.java` y selecciona la opción **Run Main.main()** 
	o presiona el botón verde de reproducción (*Run*).
4.  **Verificar salidas por Consola:** El programa se ejecutará de forma automática y mostrará:
    *   La confirmación del estado de la carga de datos.
    *   La lista completa de la flota formateada.
    *   Los resultados filtrados para el tipo de vehículo especificado (en este caso, `"Camion"`).