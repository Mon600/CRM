package app.application.cases.user.commands;

import java.util.UUID;

public record EditCommand(
        UUID id,
        String name,
        String surname,
        String email,
        String phone
) {
}