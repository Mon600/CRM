package app.domain.model;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class Ticket extends BaseModel {
    private String title;
    private String description;
    private UUID clientId;
    private ProblemType problemType;
    private TicketStatus status;

    public Ticket(String title, String description, UUID clientId,  ProblemType problemType) {
        super();
        this.title = title;
        this.description = description;
        this.clientId = clientId;
        this.status = TicketStatus.OPEN;
    }

    public Ticket(
            UUID id,
            String title,
            String description,
            UUID clientId,
            TicketStatus status,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        super(id, createdAt, updatedAt);
        this.title = title;
        this.description = description;
        this.clientId = clientId;
        this.status = status;
    }
}
