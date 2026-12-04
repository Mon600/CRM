package app.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
public class Client extends BaseModel {
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
    private final List<UUID> tickets = new ArrayList<>();
    private LocalDateTime lastConsult;


    public Client(String name, String surname, String email, String phoneNumber) {
        super();
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.lastConsult = LocalDateTime.now();
    }

    public Client(
            UUID id,
            String name,
            String surname,
            String email,
            String phoneNumber,
            List<UUID> tickets,
            LocalDateTime lastConsult,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        super(id, createdAt, updatedAt);
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.tickets.addAll(tickets);
        this.lastConsult = lastConsult;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Client client = (Client) o;
        return Objects.equals(name, client.name) &&
                Objects.equals(surname, client.surname) &&
                Objects.equals(email, client.email) &&
                Objects.equals(phoneNumber, client.phoneNumber) &&
                Objects.equals(lastConsult, client.lastConsult);
    }
}
