package app.application.cases.auth.commands;

import java.util.UUID;

public record ChangePasswordCommand(
        UUID id,
        String oldPassword,
        String newPassword
) { }