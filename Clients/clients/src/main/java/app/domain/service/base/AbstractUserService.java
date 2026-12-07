package app.domain.service.base;



import app.domain.exceptions.InvalidDataException;
import app.domain.exceptions.NotFoundException;
import app.domain.model.base.BaseUserModel;
import app.domain.repository.base.BaseUserRepository;
import app.domain.service.UserService;

import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.io.Serializable;
import java.util.Optional;
import java.util.UUID;

public class AbstractUserService <
        T extends BaseUserModel,
        ID extends Serializable
        > implements UserService<T, ID> {
    protected final PasswordEncoder passwordEncoder;
    protected final BaseUserRepository<T, ID> repository;
    private final String dummyHash;

    public AbstractUserService(BaseUserRepository<T, ID> repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.dummyHash = passwordEncoder.encode("dummy" + UUID.randomUUID());
    }

    @Override
    @Transactional(rollbackOn =  Exception.class)
    public T register(T user, String rawPassword) {
        String hashedPassword = passwordEncoder.encode(rawPassword);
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

        if (passwordEncoder.matches(rawPassword, hashedPassword) && userOpt.isPresent()) {
            return userOpt.get();
        } else {
            throw new InvalidDataException("Неверный пароль или email");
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
        if (passwordEncoder.matches(rawOldPassword, existsUser.getHashedPassword())) {
            existsUser.setHashedPassword(passwordEncoder.encode(rawNewPassword));
            return repository.saveAndFlush(existsUser);
        } else {
            throw new InvalidDataException("Неверный пароль.");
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
