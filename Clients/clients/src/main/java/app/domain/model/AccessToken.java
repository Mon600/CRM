package app.domain.model;

import app.domain.model.base.BaseTokenModel;
import lombok.Getter;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class AccessToken extends BaseTokenModel {


    public AccessToken(
            UUID jti,
            String token,
            Role role,
            UUID subject,
            Instant expiresAt) {
        super(jti, token, role, subject, expiresAt);
    }
}