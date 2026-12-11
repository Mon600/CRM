package app.application.cases.user.results;


import java.time.Instant;
import java.util.UUID;

public record BaseUserResult(
        UUID id,
        String name,
        String surname,
        String email,
        String phone,
        String role,
        Instant createdAt,
        Instant updatedAt
) {}