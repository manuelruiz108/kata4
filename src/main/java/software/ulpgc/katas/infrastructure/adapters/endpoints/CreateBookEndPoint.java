package software.ulpgc.katas.adapters.endpoints;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import io.javalin.http.Context;
import software.ulpgc.katas.adapters.EndPoint;
import software.ulpgc.katas.domain.Book;
import software.ulpgc.katas.usecases.CreateBookUseCase;

import java.util.Map;

public class CreateBookEndPoint implements EndPoint {
    private final CreateBookUseCase useCase;
    private final Context context;
    private final Gson gson = new Gson();

    private CreateBookEndPoint(CreateBookUseCase useCase, Context context) {
        this.useCase = useCase;
        this.context = context;
    }

    public static EndPoint use(CreateBookUseCase useCase, Context context) {
        return new CreateBookEndPoint(useCase, context);
    }

    @Override
    public void execute() {
        try {
            Book created = useCase.execute(gson.fromJson(context.body(), Book.class));
            context.status(201)
                    .contentType("application/json")
                    .result(gson.toJson(created));
        } catch (JsonSyntaxException e) {
            sendError(400, "JSON inválido");
        } catch (IllegalArgumentException e) {
            sendError(400, e.getMessage());
        }
    }

    private void sendError(int status, String message) {
        context.status(status)
                .contentType("application/json")
                .result(gson.toJson(Map.of("error", message)));
    }
}