package software.ulpgc.katas.usecases;

import software.ulpgc.katas.domain.Book;
import software.ulpgc.katas.ports.BookRepository;
import java.util.concurrent.atomic.AtomicInteger;

public class CreateBookUseCase {
    private final BookRepository repository;
    private final AtomicInteger sequence = new AtomicInteger(1);

    public CreateBookUseCase(BookRepository repository) {
        this.repository = repository;
    }

    public Book execute(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("El cuerpo de la petición es obligatorio");
        }
        return repository.save(book.validate().withId(String.valueOf(sequence.getAndIncrement())));
    }
}