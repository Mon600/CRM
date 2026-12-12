package app.infrastructure.persistence.mapper;

import app.domain.model.Role;
import com.google.protobuf.Timestamp;
import org.mapstruct.Mapper;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface CommonTypeMapper {
    default String uuidToString(UUID uuid) {
        return uuid != null ? uuid.toString() : "";
    }

    default Role stringToRole(String role) {
        return role != null ? Role.valueOf(role) : null;
    }

    default String roleToString(Role role) {
        return role != null ? role.name() : "";
    }

    default Timestamp instantToTimestamp(Instant instant) {
        if (instant == null) return null;
        return Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }


    default LocalDateTime instantToLocalDateTime(Instant instant) {
        if (instant == null) return null;
        return LocalDateTime.ofInstant(instant, ZoneOffset.UTC);
    }

    default Instant localDateTimeToInstant(LocalDateTime localDateTime) {
        if (localDateTime == null) return null;
        return localDateTime.toInstant(ZoneOffset.UTC);
    }
}