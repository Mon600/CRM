package app.infrastructure.persistence.entity.base;


import java.time.Instant;
import java.util.UUID;

public interface BaseEntity {
    UUID getId();

    Instant getCreatedAt();
    void setCreatedAt(Instant createdAt);

    Instant getUpdatedAt();
    void setUpdatedAt(Instant updatedAt);
}