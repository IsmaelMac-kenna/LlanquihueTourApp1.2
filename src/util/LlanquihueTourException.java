package util;

public class LlanquihueTourException extends RuntimeException {
    public LlanquihueTourException(String message) {
        super(message);
    }
// Exception para cuando no encuentre el archivo o documento
    public LlanquihueTourException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
