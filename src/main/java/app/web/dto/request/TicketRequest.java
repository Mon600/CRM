package app.web.dto.request;

import jakarta.validation.constraints.*;

import java.util.UUID;

public record TicketRequest (
    @NotNull(message = "Поле \"UUID\" не может быть равно null")
    UUID clientId,

    @Size(max=128)
    @NotBlank(message = "Заполните поле \"Заголовок\"")
    String title,

    @Size(max=1024)
    @NotBlank(message = "Заполните поле \"Описание\"")
    String description
) {}
