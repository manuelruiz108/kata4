package software.ulpgc.katas.usecases;

import software.ulpgc.katas.domain.Book;
import software.ulpgc.katas.ports.BookRepository;
import java.util.List;

public class GetBooksUseCase {
    private final BookRepository repository;

    public GetBooksUseCase(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> execute() {
        return repository.findAll();
    }
}