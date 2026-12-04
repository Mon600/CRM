package app.web.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TicketEditRequest (
        @Size(max=128)
        @NotBlank(message = "Заполните поле \"Заголовок\"")
        String title,

        @Size(max=1024)
        @NotBlank(message = "Заполните поле \"Описание\"")
        String description,

        @Size(max=32)
        @NotBlank(message = "Заполните поле \"Статус\"")
        String status,

        @Size(max = 32)
        @NotBlank(message = "Заполните поле \"Тип проблемы\"")
        String problemType
) {}
