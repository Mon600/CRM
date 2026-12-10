package app.infrastructure.persistence.entity.base;

import app.domain.model.Role;

public interface UserEntityInterface extends BaseEntityInterface {

    void setFirstName(String name);
    String getFirstName();

    void setLastName(String surname);
    String getLastName();

    void setEmail(String email);
    String getEmail();

    void setPhoneNumber(String phoneNumber);
    String getPhoneNumber();

    void setHashedPassword(String hashedPassword);
    String getHashedPassword();

    void setRole(Role role);
    Role getRole();

}