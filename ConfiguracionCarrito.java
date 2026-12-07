package mx.com.cuh.tendak.configuracion;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import mx.com.cuh.tendak.excepciones.ClaveConfiguracionNoValidaException;

/**
 * Multiton: conserva una instancia reutilizable por cada clave de configuración.
 */
public final class ConfiguracionCarrito {

    private static final Map<String, ConfiguracionCarrito> INSTANCIAS =
        new LinkedHashMap<>();

    private static final Map<String, Integer> VELOCIDADES_PERMITIDAS;

    static {
        Map<String, Integer> perfiles = new LinkedHashMap<>();
        perfiles.put("PRACTICA", 100);
        perfiles.put("NORMAL", 180);
        perfiles.put("DEMOSTRACION", 140);
        VELOCIDADES_PERMITIDAS = Collections.unmodifiableMap(perfiles);
    }

    private final String clave;
    private final int velocidadMaxima;

    private ConfiguracionCarrito(String clave, int velocidadMaxima) {
        this.clave = clave;
        this.velocidadMaxima = velocidadMaxima;
    }

    /**
     * Devuelve la instancia asociada a la clave o la crea si no existe.
     */
    public static synchronized ConfiguracionCarrito obtener(String claveSolicitada) {
        String clave = normalizarYValidar(claveSolicitada);

        ConfiguracionCarrito instancia = INSTANCIAS.get(clave);
        if (instancia == null) {
            instancia = new ConfiguracionCarrito(
                clave,
                VELOCIDADES_PERMITIDAS.get(clave)
            );
            INSTANCIAS.put(clave, instancia);
            System.out.println("[Multiton] Nueva configuración creada: " + clave);
        } else {
            System.out.println("[Multiton] Se reutilizó la configuración: " + clave);
        }
        return instancia;
    }

    private static String normalizarYValidar(String claveSolicitada) {
        if (claveSolicitada == null || claveSolicitada.isBlank()) {
            throw new IllegalArgumentException(
                "La clave de configuración no puede ser nula ni estar vacía."
            );
        }

        String clave = claveSolicitada.trim().toUpperCase();

        if (!VELOCIDADES_PERMITIDAS.containsKey(clave)) {
            Set<String> clavesValidas = VELOCIDADES_PERMITIDAS.keySet();
            throw new ClaveConfiguracionNoValidaException(
                "La clave '" + clave + "' no está definida. Claves válidas: "
                + String.join(", ", clavesValidas) + "."
            );
        }

        return clave;
    }

    public String obtenerClave() {
        return clave;
    }

    public int obtenerVelocidadMaxima() {
        return velocidadMaxima;
    }

    /**
     * Elimina una instancia del registro. Una solicitud posterior crea otra.
     */
    public static synchronized void liberarInstancia(String claveSolicitada) {
        String clave = normalizarYValidar(claveSolicitada);
        if (INSTANCIAS.remove(clave) != null) {
            System.out.println("[Multiton] Instancia liberada: " + clave);
        } else {
            System.out.println("[Multiton] No había instancia registrada para: " + clave);
        }
    }

    /**
     * Vacía el registro. Las referencias que ya tengan otros objetos siguen vivas.
     */
    public static synchronized void liberarTodas() {
        INSTANCIAS.clear();
        System.out.println("[Multiton] Se liberaron todas las referencias del registro.");
    }
}
