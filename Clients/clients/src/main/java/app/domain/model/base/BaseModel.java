package app.domain.model.base;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
public abstract class BaseModel {
    private UUID id;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BaseModel() {
        this.id = null;
        this.createdAt = null;
        this.updatedAt = null;
    }

    public BaseModel(UUID id, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }


}
