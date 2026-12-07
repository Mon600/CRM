package app.domain.model.base;

import app.domain.model.Role;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
public abstract class BaseUserModel extends BaseModel {
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
    private Role role;
    private String hashedPassword;
}
