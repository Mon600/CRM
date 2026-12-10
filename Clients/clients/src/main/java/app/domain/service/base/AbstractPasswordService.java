package app.domain.service.base;

import app.domain.exceptions.NotFoundException;
import app.domain.exceptions.PasswordMatchesException;
import app.domain.model.base.BaseUserModel;
import app.domain.port.repository.RefreshTokenRepository;
import app.domain.port.cache.base.BaseCacheRepository;
import app.domain.port.repository.base.BaseUserRepository;
import app.domain.service.PasswordService;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64.Encoder;
import java.util.HexFormat;

import org.springframework.security.crypto.password.PasswordEncoder;

import static java.util.Base64.getUrlEncoder;

/**
 * Abstract password service for password encoding and recovery. Using redis by default.
 * @param <T> - User domain model
 */

public abstract class AbstractPasswordService<T extends BaseUserModel> implements PasswordService {
    private final PasswordEncoder passwordEncoder;
    private final BaseUserRepository<T> userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final BaseCacheRepository<String> cacheRepository;
    private final String cacheKeyPrefix;
    private final SecureRandom secureRandom = new SecureRandom();
    private static final Encoder base64Encoder = getUrlEncoder().withoutPadding();

    public AbstractPasswordService(
            BaseUserRepository<T> userRepository,
            RefreshTokenRepository refreshTokenRepository,
            BaseCacheRepository<String> cacheRepository,
            PasswordEncoder passwordEncoder,
            String cacheKeyPrefix
    ) {

        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.cacheRepository = cacheRepository;
        this.passwordEncoder = passwordEncoder;
        this.cacheKeyPrefix = cacheKeyPrefix;
    }

    @Override
    public String encode(String password) {
        return passwordEncoder.encode(password);
    }

    @Override
    public Boolean validate(String rawPassword, String hashedPassword) {
        return passwordEncoder.matches(rawPassword, hashedPassword);
    }

    @Override
    public String generateResetToken(String email) {
        byte[] randomBytes = new byte[32];
        secureRandom.nextBytes(randomBytes);
        String token = base64Encoder.encodeToString(randomBytes);
        String key = buildKey(token);
        cacheRepository.putCache(key, email);
        return token;
    }

    @Override
    public void resetPassword(String token, String newPassword) {
        String key = buildKey(token);
        String value = cacheRepository.getByKey(key);
        T user = userRepository.getByEmail(value).orElseThrow(() -> new NotFoundException("Wrong reset token"));
        if (validate(newPassword, user.getHashedPassword())) {
            throw new PasswordMatchesException("You cannot set a password that is the same as the old one");
        }
        user.setHashedPassword(encode(newPassword));
        userRepository.save(user);
        refreshTokenRepository.deleteAllByUserId(user.getId());
        cacheRepository.removeCache(key);
    }


    private String buildKey(String token) {
        return cacheKeyPrefix + hashToken(token);
    }

    private String hashToken(String rawToken) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(rawToken.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm not available", e);
        }

    }

}