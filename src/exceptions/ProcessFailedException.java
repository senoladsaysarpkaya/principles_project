package exceptions;

public class ProcessFailedException extends RuntimeException {
    public ProcessFailedException(String message) {
        super(message);
    }
}
