package app.domain.service.base;

import app.domain.exceptions.InvalidDataException;
import app.domain.exceptions.NotFoundException;
import app.domain.exceptions.PasswordMatchesException;
import app.domain.model.base.BaseUserModel;
import app.domain.port.repository.RefreshTokenRepository;
import app.domain.port.repository.base.BaseUserRepository;
import app.domain.service.PasswordService;
import app.domain.service.UserService;

import java.util.Optional;
import java.util.UUID;

/**
 *  Abstract user service for base operations on users
 * @param <T> - User domain type
 */

public class AbstractUserService <T extends BaseUserModel> implements UserService<T> {
    protected final PasswordService passwordService;
    protected final RefreshTokenRepository refreshTokenRepository;
    protected final BaseUserRepository<T> repository;
    private final String dummyHash;

    public AbstractUserService(
            PasswordService passwordService,
            BaseUserRepository<T> repository,
            RefreshTokenRepository refreshTokenRepository
    ) {
        this.passwordService = passwordService;
        this.repository = repository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.dummyHash = passwordService.encode("dummy" + UUID.randomUUID());
    }

    @Override
    public T create(T user, String rawPassword) {
        String hashedPassword = passwordService.encode(rawPassword);
        user.setHashedPassword(hashedPassword);
        return repository.saveAndFlush(user);
    }

    @Override
    public T get(UUID id) {
        return repository.getById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
    }

    @Override
    public T getProtected(String email, String rawPassword) {
        Optional<T> userOpt = repository.getByEmail(email);

        String hashedPassword = userOpt
                .map(T::getHashedPassword)
                .orElse(dummyHash);

        if (passwordService.validate(rawPassword, hashedPassword) && userOpt.isPresent()) {
            return userOpt.get();
        } else {
            throw new InvalidDataException("Wrong password or email");
        }
    }

    @Override
    public T getByEmail(String email) {
        return repository.getByEmail(email)
                .orElseThrow(() -> new NotFoundException("Not found."));
    }

    @Override
    public T edit(UUID id, T user) {
        T existsUser = repository.getById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
        existsUser.setName(user.getName());
        existsUser.setSurname(user.getSurname());
        existsUser.setEmail(user.getEmail());
        existsUser.setPhoneNumber(user.getPhoneNumber());
        return repository.saveAndFlush(existsUser);
    }

    @Override
    public T changePassword(UUID id, String rawOldPassword, String rawNewPassword) {
        T existsUser = repository.getById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
        if (rawOldPassword.equals(rawNewPassword)) {
            throw new PasswordMatchesException("You cannot set a password that is the same as the old one");
        }
        if (passwordService.validate(rawOldPassword, existsUser.getHashedPassword())) {
            existsUser.setHashedPassword(passwordService.encode(rawNewPassword));
            refreshTokenRepository.deleteAllByUserId(existsUser.getId());
            return repository.saveAndFlush(existsUser);
        } else {
            throw new InvalidDataException("Wrong password.");
        }
    }

    @Override
    public T delete(UUID id) throws NotFoundException {
        T existsUser = repository.getById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
        repository.delete(existsUser);
        return existsUser;
    }
}