package software.ulpgc.katas.adapters;

import com.google.gson.Gson;
import software.ulpgc.katas.ports.SeriesSerializer;

public class JsonSeriesSerializer implements SeriesSerializer {
    private final Gson gson = new Gson();

    @Override
    public String serialize(int[] series) {
        return gson.toJson(series);
    }
}