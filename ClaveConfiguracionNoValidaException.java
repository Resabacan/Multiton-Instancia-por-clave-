package mx.com.cuh.tendak.excepciones;

/**
 * Se lanza cuando una clave no corresponde a un perfil permitido.
 */
public class ClaveConfiguracionNoValidaException extends RuntimeException {

    public ClaveConfiguracionNoValidaException(String mensaje) {
        super(mensaje);
    }
}
