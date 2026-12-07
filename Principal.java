package mx.com.cuh.tendak.app;

import mx.com.cuh.tendak.configuracion.ConfiguracionCarrito;
import mx.com.cuh.tendak.excepciones.ClaveConfiguracionNoValidaException;

/**
 * Demuestra reutilización por clave, claves diferentes y ciclo de vida.
 */
public class Principal {

    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN MULTITON - TENDAK 2WD ===");

        // Dos solicitudes con la misma clave deben devolver el mismo objeto.
        ConfiguracionCarrito configuracionNormal =
            ConfiguracionCarrito.obtener("NORMAL");
        ConfiguracionCarrito configuracionNormalRepetida =
            ConfiguracionCarrito.obtener(" normal ");

        System.out.println("¿La clave NORMAL devuelve el mismo objeto? "
            + (configuracionNormal == configuracionNormalRepetida));

        // Una clave diferente debe tener su propia instancia.
        ConfiguracionCarrito configuracionPractica =
            ConfiguracionCarrito.obtener("PRACTICA");

        System.out.println("¿NORMAL y PRACTICA son objetos diferentes? "
            + (configuracionNormal != configuracionPractica));

        System.out.println("[Configuración " + configuracionNormal.obtenerClave()
            + "] Velocidad máxima configurada: "
            + configuracionNormal.obtenerVelocidadMaxima());
        System.out.println("[Configuración " + configuracionPractica.obtenerClave()
            + "] Velocidad máxima configurada: "
            + configuracionPractica.obtenerVelocidadMaxima());

        // Clave desconocida: se informa sin detener abruptamente la aplicación.
        try {
            ConfiguracionCarrito.obtener("CARRERA");
        } catch (ClaveConfiguracionNoValidaException error) {
            System.out.println("[Controlado] " + error.getMessage());
        }

        // Ciclo de vida: liberar y volver a solicitar crea una instancia nueva.
        ConfiguracionCarrito.liberarInstancia("NORMAL");
        ConfiguracionCarrito configuracionNormalNueva =
            ConfiguracionCarrito.obtener("NORMAL");

        System.out.println("¿La instancia NORMAL posterior a liberar es nueva? "
            + (configuracionNormal != configuracionNormalNueva));

        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
