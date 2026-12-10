package app.infrastructure.persistence.entity.base;


import java.time.LocalDateTime;
import java.util.UUID;

public interface BaseEntityInterface {
    UUID getId();

    LocalDateTime getCreatedAt();
    void setCreatedAt(LocalDateTime createdAt);

    LocalDateTime getUpdatedAt();
    void setUpdatedAt(LocalDateTime updatedAt);
}