package app.infrastructure.mapper.data;

import app.datalayer.entity.RefreshTokenEntity;

import app.domain.model.RefreshToken;
import app.domain.model.Role;
import app.infrastructure.mapper.config.PersistenceMapperConfig;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;


@Mapper(config = PersistenceMapperConfig.class)
public interface RefreshTokenPersistenceMapper extends BasePersistenceMapper<RefreshToken, RefreshTokenEntity> {

    @Mapping(source = "subject", target = "userId")
    @Mapping(source = "role", target = "userRole")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hashedToken", source = "rawToken", qualifiedByName = "hashToken")
    RefreshTokenEntity toEntity(RefreshToken domain);

    @Override
    @Mapping(source = "userId", target = "subject")
    @Mapping(source = "userRole", target = "role")
    @Mapping(target = "rawToken", ignore = true)
    RefreshToken toDomain(RefreshTokenEntity entity);

    @Named("hashToken")
    default String hashToken(String rawToken) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(rawToken.getBytes(StandardCharsets.UTF_8));
        return HexFormat.of().formatHex(hashBytes);
    }
}
