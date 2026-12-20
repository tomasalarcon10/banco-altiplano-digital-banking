package co.altiplano.banca.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String entidad, Object id) {
        super(entidad + " " + id);
    }
}
