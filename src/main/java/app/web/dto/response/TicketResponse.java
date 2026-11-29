package app.web.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record TicketResponse(
    UUID uuid,
    String title,
    String description,
    String status,
    UUID clientId,
    LocalDateTime created,
    LocalDateTime updated
) {
}
