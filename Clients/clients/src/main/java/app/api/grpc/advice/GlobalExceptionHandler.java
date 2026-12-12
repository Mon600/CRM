package app.api.grpc.advice;

import app.domain.exceptions.InvalidDataException;
import app.domain.exceptions.NotFoundException;
import app.domain.exceptions.PasswordMatchesException;
import io.grpc.Status;
import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.grpc.server.advice.GrpcAdvice;
import org.springframework.grpc.server.advice.GrpcExceptionHandler;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

@Slf4j
@GrpcAdvice
public class GlobalExceptionHandler {

    @GrpcExceptionHandler(InvalidDataException.class)
    public Status handleIncorrectPassword(InvalidDataException ex) {
        log.error(ex.getMessage(), ex);
        String message = "Wrong email or password. Check data to correct and try again";
        return Status.UNAUTHENTICATED.withDescription(message);
    }

    @GrpcExceptionHandler(DataIntegrityViolationException.class)
    public Status handleConflictData(DataIntegrityViolationException ex) {
        log.error(ex.getMessage(), ex);
        String message = "Error adding data";
        return Status.ALREADY_EXISTS.withDescription(message);
    }

    @GrpcExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public Status handleOptimisticLock(ObjectOptimisticLockingFailureException ex) {
        log.error(ex.getMessage(), ex);
        String message = "Data was changed on server. Refresh the page and try again";
        return Status.ABORTED.withDescription(message);
    }

    @GrpcExceptionHandler({ValidationException.class, IllegalArgumentException.class})
    public Status handleValidation(Exception ex) {
        log.error(ex.getMessage(), ex);
        String message = "Incorrect data";
        return Status.INVALID_ARGUMENT.withDescription(message);
    }

    @GrpcExceptionHandler(PasswordMatchesException.class)
    public Status handlePasswordMatches(PasswordMatchesException ex) {
        log.error(ex.getMessage(), ex);
        String message = "Current password match with new password";
        return Status.INVALID_ARGUMENT.withDescription(message);
    }

    @GrpcExceptionHandler(NotFoundException.class)
    public Status handleClientNotFound(NotFoundException ex) {
        log.error(ex.getMessage(), ex);
        return Status.NOT_FOUND.withDescription(ex.getMessage());
    }

    @GrpcExceptionHandler(Exception.class)
    public Status handleException(Exception ex) {
        log.error(ex.getMessage(), ex);
        String message = "Internal error";
        return Status.INTERNAL.withDescription(message);
    }
}