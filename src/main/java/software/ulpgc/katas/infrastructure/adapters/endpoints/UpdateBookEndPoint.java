package software.ulpgc.katas.adapters.endpoints;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import io.javalin.http.Context;
import software.ulpgc.katas.adapters.EndPoint;
import software.ulpgc.katas.domain.Book;
import software.ulpgc.katas.domain.BookNotFoundException;
import software.ulpgc.katas.usecases.UpdateBookUseCase;

import java.util.Map;

public class UpdateBookEndPoint implements EndPoint {
    private final UpdateBookUseCase useCase;
    private final Context context;
    private final Gson gson = new Gson();

    private UpdateBookEndPoint(UpdateBookUseCase useCase, Context context) {
        this.useCase = useCase;
        this.context = context;
    }

    public static EndPoint use(UpdateBookUseCase useCase, Context context) {
        return new UpdateBookEndPoint(useCase, context);
    }

    @Override
    public void execute() {
        try {
            Book updated = useCase.execute(context.pathParam("id"), gson.fromJson(context.body(), Book.class));
            context.status(200)
                    .contentType("application/json")
                    .result(gson.toJson(updated));
        } catch (JsonSyntaxException e) {
            sendError(400, "JSON inválido");
        } catch (IllegalArgumentException e) {
            sendError(400, e.getMessage());
        } catch (BookNotFoundException e) {
            sendError(404, e.getMessage());
        }
    }

    private void sendError(int status, String message) {
        context.status(status)
                .contentType("application/json")
                .result(gson.toJson(Map.of("error", message)));
    }
}