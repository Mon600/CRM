package app.grpc.exceptions;

import app.domain.exceptions.NotFoundException;
import app.domain.exceptions.PasswordMatchesException;
import io.grpc.Status;
import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.grpc.server.advice.GrpcAdvice;
import org.springframework.grpc.server.advice.GrpcExceptionHandler;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

@GrpcAdvice
@Slf4j
public class GlobalExceptionHandler {
    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @GrpcExceptionHandler(DataIntegrityViolationException.class)
    public Status handleConflictData(DataIntegrityViolationException ex) {
        logger.error(ex.getMessage(), ex);
        String message = "Ошибка добавления пользователя: ";
        return Status.ALREADY_EXISTS.withDescription(message + ex.getMessage());
    }

    @GrpcExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public Status handleOptimisticLock(ObjectOptimisticLockingFailureException ex) {
        logger.error(ex.getMessage(), ex);
        String message = "Данные были изменены другим пользователем. Обновите страницу.";
        return Status.ABORTED.withDescription(message);
    }

    @GrpcExceptionHandler({ValidationException.class, IllegalArgumentException.class})
    public Status handleValidation(Exception ex) {
        logger.error(ex.getMessage(), ex);
        String message = "Проверьте корректность введенных данных.";
        return Status.INVALID_ARGUMENT.withDescription(message);
    }

    @GrpcExceptionHandler(PasswordMatchesException.class)
    public Status handlePasswordMatches(PasswordMatchesException ex) {
        logger.error(ex.getMessage(), ex);
        String message = "Новый пароль совпадает со старым.";
        return Status.INVALID_ARGUMENT.withDescription(message);
    }

    @GrpcExceptionHandler(NotFoundException.class)
    public Status handleClientNotFound(NotFoundException ex) {
        logger.error(ex.getMessage(), ex);
        return Status.NOT_FOUND.withDescription(ex.getMessage());
    }

    @GrpcExceptionHandler(Exception.class)
    public Status handleException(Exception ex) {
        logger.error(ex.getMessage(), ex);
        return Status.INTERNAL.withDescription(ex.getMessage());
    }
}
