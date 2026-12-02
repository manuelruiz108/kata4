package software.ulpgc.katas.domain;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String id) {
        super("No existe ningún libro con id: " + id);
    }
}