package hu.nye.service.exceptions;

public class MapFileContainsOverlappingCarsException extends RuntimeException {
    public MapFileContainsOverlappingCarsException(String message) {
        super(message);
    }
}
