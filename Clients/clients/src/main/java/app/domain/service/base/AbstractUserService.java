package app.domain.service.base;



import app.domain.exceptions.InvalidDataException;
import app.domain.exceptions.NotFoundException;
import app.domain.exceptions.PasswordMatchesException;
import app.domain.model.base.BaseUserModel;
import app.domain.repository.base.BaseUserRepository;
import app.domain.service.PasswordService;
import app.domain.service.UserService;

import jakarta.transaction.Transactional;

import java.io.Serializable;
import java.util.Optional;
import java.util.UUID;

/**
 *  Abstract user service for base operations on users
 * @param <T> - User domain type
 * @param <ID> - Identification type
 */

public class AbstractUserService <
        T extends BaseUserModel,
        ID extends Serializable
        > implements UserService<T, ID> {
    protected final PasswordService passwordService;
    protected final BaseUserRepository<T, ID> repository;
    private final String dummyHash;

    public AbstractUserService(
            PasswordService passwordService,
            BaseUserRepository<T, ID> repository
    ) {
        this.passwordService = passwordService;
        this.repository = repository;
        this.dummyHash = passwordService.encode("dummy" + UUID.randomUUID());
    }

    @Override
    @Transactional(rollbackOn =  Exception.class)
    public T register(T user, String rawPassword) {
        String hashedPassword = passwordService.encode(rawPassword);
        user.setHashedPassword(hashedPassword);
        return repository.saveAndFlush(user);
    }

    @Override
    public T get(ID id) {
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
    @Transactional(rollbackOn =  Exception.class)
    public T edit(ID id, T user) {
        T existsUser = repository.getById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
        existsUser.setName(user.getName());
        existsUser.setSurname(user.getSurname());
        existsUser.setEmail(user.getEmail());
        existsUser.setPhoneNumber(user.getPhoneNumber());
        return repository.saveAndFlush(existsUser);
    }

    @Override
    @Transactional(rollbackOn =  Exception.class)
    public T changePassword(ID id, String rawOldPassword, String rawNewPassword) {
        T existsUser = repository.getById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
        if (rawOldPassword.equals(rawNewPassword)) {
            throw new PasswordMatchesException("You cannot set a password that is the same as the old one");
        }
        if (passwordService.validate(rawOldPassword, existsUser.getHashedPassword())) {
            existsUser.setHashedPassword(passwordService.encode(rawNewPassword));
            return repository.saveAndFlush(existsUser);
        } else {
            throw new InvalidDataException("Wrong password.");
        }
    }


    @Override
    @Transactional(rollbackOn =  Exception.class)
    public T delete(ID id) throws NotFoundException {
        T existsUser = repository.getById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
        repository.delete(existsUser);
        return existsUser;
    }
}
