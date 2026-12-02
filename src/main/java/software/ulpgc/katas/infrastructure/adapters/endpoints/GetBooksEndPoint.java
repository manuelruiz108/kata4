package software.ulpgc.katas.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import software.ulpgc.katas.adapters.EndPoint;
import software.ulpgc.katas.usecases.GetBooksUseCase;

public class GetBooksEndPoint implements EndPoint {
    private final GetBooksUseCase useCase;
    private final Context context;
    private final Gson gson = new Gson();

    private GetBooksEndPoint(GetBooksUseCase useCase, Context context) {
        this.useCase = useCase;
        this.context = context;
    }

    public static EndPoint use(GetBooksUseCase useCase, Context context) {
        return new GetBooksEndPoint(useCase, context);
    }

    @Override
    public void execute() {
        context.status(200)
                .contentType("application/json")
                .result(gson.toJson(useCase.execute()));
    }
}