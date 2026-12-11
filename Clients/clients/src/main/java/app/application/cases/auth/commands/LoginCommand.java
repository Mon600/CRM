package app.application.cases.auth.commands;

public record LoginCommand(
        String email,
        String password) { }