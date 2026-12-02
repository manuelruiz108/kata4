package software.ulpgc.katas.usecases;

import software.ulpgc.katas.domain.FibonacciSeries;
import software.ulpgc.katas.ports.SeriesSerializer;
import software.ulpgc.katas.ports.UseCase;

public class FibonacciCalculationUseCase implements UseCase {
    private final SeriesSerializer serializer;

    public FibonacciCalculationUseCase(SeriesSerializer serializer) {
        this.serializer = serializer;
    }

    @Override
    public String execute(String value) {
        return serializer.serialize(FibonacciSeries.calculate(parse(value)));
    }

    private int parse(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El parámetro 'n' es obligatorio");
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El parámetro 'n' debe ser un número entero");
        }
    }
}