package software.ulpgc.katas;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import software.ulpgc.katas.adapters.InMemoryBookRepository;
import software.ulpgc.katas.adapters.JsonSeriesSerializer;
import software.ulpgc.katas.adapters.endpoints.*;
import software.ulpgc.katas.ports.BookRepository;
import software.ulpgc.katas.ports.UseCase;
import software.ulpgc.katas.usecases.*;

public class Main {
    public static void main(String[] args) {
        Javalin.create(Main::configure)
                .start(8081);
    }

    private static void configure(JavalinConfig config) {
        UseCase fibonacci = new software.ulpgc.katas.usecases.FibonacciCalculationUseCase(new JsonSeriesSerializer());
        BookRepository repository = new InMemoryBookRepository();
        software.ulpgc.katas.usecases.GetBooksUseCase getBooks = new software.ulpgc.katas.usecases.GetBooksUseCase(repository);
        software.ulpgc.katas.usecases.CreateBookUseCase createBook = new software.ulpgc.katas.usecases.CreateBookUseCase(repository);
        software.ulpgc.katas.usecases.UpdateBookUseCase updateBook = new software.ulpgc.katas.usecases.UpdateBookUseCase(repository);

        config.routes.get("/hola/{name}", ctx -> software.ulpgc.katas.adapters.endpoints.HolaEndPoint.use(ctx).execute());
        config.routes.get("/fibonacci", ctx -> software.ulpgc.katas.adapters.endpoints.FibonacciEndPoint.use(fibonacci, ctx).execute());

        config.routes.get("/libros", ctx -> software.ulpgc.katas.adapters.endpoints.GetBooksEndPoint.use(getBooks, ctx).execute());
        config.routes.post("/libros", ctx -> software.ulpgc.katas.adapters.endpoints.CreateBookEndPoint.use(createBook, ctx).execute());
        config.routes.put("/libros/{id}", ctx -> software.ulpgc.katas.adapters.endpoints.UpdateBookEndPoint.use(updateBook, ctx).execute());
    }
}