package app.datalayer.interfaces;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public interface UserEntityInterface<ID extends Serializable> extends BaseEntityInterface<ID> {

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

    void setRole(String role);
    String getRole();

}
