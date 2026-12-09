package app.domain.exceptions;

public class PasswordMatchesException extends RuntimeException {
    public PasswordMatchesException(String message) {
        super(message);
    }
}
