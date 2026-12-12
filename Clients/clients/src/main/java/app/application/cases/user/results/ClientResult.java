package app.application.cases.user.results;

import java.time.Instant;

public record ClientResult (
        BaseUserResult userResult,
        Instant lastConsult
) { }