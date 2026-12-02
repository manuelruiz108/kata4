package software.ulpgc.katas.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import software.ulpgc.katas.adapters.EndPoint;
import software.ulpgc.katas.ports.UseCase;

import java.util.Map;

public class FibonacciEndPoint implements EndPoint {
    private final UseCase useCase;
    private final Context context;
    private final Gson gson = new Gson();

    private FibonacciEndPoint(UseCase useCase, Context context) {
        this.useCase = useCase;
        this.context = context;
    }

    public static EndPoint use(UseCase useCase, Context context) {
        return new FibonacciEndPoint(useCase, context);
    }

    @Override
    public void execute() {
        try {
            context.status(200)
                    .contentType("application/json")
                    .result(useCase.execute(context.queryParam("n")));
        } catch (IllegalArgumentException e) {
            context.status(400)
                    .contentType("application/json")
                    .result(gson.toJson(Map.of("error", e.getMessage())));
        }
    }
}