package app.domain.model.base;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
public abstract class BaseModel {
    private UUID id;
    private Long version;
    private final Instant createdAt;
    private Instant updatedAt;

    public BaseModel() {
        this.version = null;
        this.id = null;
        this.createdAt = null;
        this.updatedAt = null;
    }

    public BaseModel(UUID id, Long version, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.version = version;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}