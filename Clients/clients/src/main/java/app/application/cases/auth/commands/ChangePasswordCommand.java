package app.application.cases.auth.commands;

public record ChangePasswordCommand(
        String oldPassword,
        String newPassword,
        String accessToken
) { }