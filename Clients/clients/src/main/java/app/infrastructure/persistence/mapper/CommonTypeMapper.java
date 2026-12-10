package app.infrastructure.persistence.mapper;

import app.domain.model.Role;
import com.google.type.DateTime;
import org.mapstruct.Mapper;

import java.time.LocalDateTime;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface CommonTypeMapper {
    default String uuidToString(UUID uuid) {
        return uuid != null ? uuid.toString() : "";
    }

    default UUID stringToUuid(String uuid) {
        return uuid != null ? UUID.fromString(uuid) : null;
    }

    default DateTime locatDateTimeToDateTime(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        return DateTime.newBuilder()
                .setYear(localDateTime.toLocalDate().getYear())
                .setMonth(localDateTime.getMonthValue())
                .setDay(localDateTime.getDayOfMonth())
                .setHours(localDateTime.getHour())
                .setMinutes(localDateTime.getMinute())
                .setSeconds(localDateTime.getSecond())
                .setNanos(localDateTime.getNano())
                .build();
    }

    default Role stringToRole(String role) {
        return role != null ? Role.valueOf(role) : null;
    }

    default String roleToString(Role role) {
        return role != null ? role.name() : "";
    }
}
