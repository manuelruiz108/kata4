package software.ulpgc.katas.usecases;

import software.ulpgc.katas.domain.Book;
import software.ulpgc.katas.domain.BookNotFoundException;
import software.ulpgc.katas.ports.BookRepository;

public class UpdateBookUseCase {
    private final BookRepository repository;

    public UpdateBookUseCase(BookRepository repository) {
        this.repository = repository;
    }

    public Book execute(String id, Book book) {
        if (book == null) {
            throw new IllegalArgumentException("El cuerpo de la petición es obligatorio");
        }
        book.validate();
        return repository.findById(id)
                .map(existing -> repository.save(book.withId(existing.id())))
                .orElseThrow(() -> new BookNotFoundException(id));
    }
}