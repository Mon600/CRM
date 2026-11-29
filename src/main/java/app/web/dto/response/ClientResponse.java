package app.web.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ClientResponse(
        UUID uuid,
        String name,
        String surname,
        String email,
        String phoneNumber,
        List<UUID> tickets,
        LocalDateTime lastConsult,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {}
