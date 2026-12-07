package app.datalayer.interfaces;


import java.time.LocalDateTime;

public interface BaseEntityInterface <ID> {
    ID getId();

    LocalDateTime getCreatedAt();
    void setCreatedAt(LocalDateTime createdAt);

    LocalDateTime getUpdatedAt();
    void setUpdatedAt(LocalDateTime updatedAt);
}
