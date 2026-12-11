package app.application.cases.auth.commands;

public record ResetPasswordCommand(
        String resetToken,
        String newPassword) {
}