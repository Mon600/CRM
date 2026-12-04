package app.domain.service.base;

import app.datalayer.interfaces.UserEntityInterface;
import app.datalayer.repository.EmailSearchableRepository;
import app.domain.exceptions.InvalidDataException;
import app.domain.exceptions.NotFoundException;
import app.domain.model.base.BaseUserModel;
import app.domain.service.UserService;
import app.infrastructure.mapper.data.BaseUserPersistenceMapper;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.io.Serializable;
import java.util.Optional;
import java.util.UUID;

public class AbstractUserService <
        T extends BaseUserModel,
        E extends UserEntityInterface,
        ID extends Serializable
        > implements UserService<T, ID> {
    protected final PasswordEncoder passwordEncoder;
    protected final EmailSearchableRepository<E, ID> repository;
    protected final BaseUserPersistenceMapper<T, E> mapper;
    private final String dummyHash;

    public AbstractUserService(EmailSearchableRepository<E, ID> repository, BaseUserPersistenceMapper<T, E> mapper, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.mapper = mapper;
        this.dummyHash = passwordEncoder.encode("dummy" + UUID.randomUUID());
    }

    @Override
    @Transactional(rollbackOn =  Exception.class)
    public T register(T user, String rawPassword) {
        E entity = mapper.toEntity(user);
        String hashedPassword = passwordEncoder.encode(rawPassword);
        entity.setHashedPassword(hashedPassword);
        E savedEntity = repository.saveAndFlush(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public T get(ID id) {
        E entity = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
        return mapper.toDomain(entity);
    }

    @Override
    public T getProtected(String email, String rawPassword) {
        Optional<E> entityOpt = repository.findByEmail(email);

        String hashedPassword = entityOpt
                .map(E::getHashedPassword)
                .orElse(dummyHash);

        if (passwordEncoder.matches(rawPassword, hashedPassword) && entityOpt.isPresent()) {
            return mapper.toDomain(entityOpt.get());
        } else {
            throw new InvalidDataException("Неверный пароль или email");
        }
    }

    @Override
    public T getByEmail(String email) {
        E entity = repository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Not found."));
        return mapper.toDomain(entity);
    }

    @Override
    @Transactional(rollbackOn =  Exception.class)
    public T edit(ID id, T user) {
        E entity = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
        entity.setFirstName(user.getName());
        entity.setLastName(user.getSurname());
        entity.setEmail(user.getEmail());
        entity.setPhoneNumber(entity.getPhoneNumber());
        repository.saveAndFlush(entity);
        return mapper.toDomain(entity);
    }

    @Override
    public T changePassword(ID id, String rawOldPassword, String rawNewPassword) {
        E entity = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
        if (passwordEncoder.matches(rawOldPassword, entity.getHashedPassword())) {
            entity.setHashedPassword(rawNewPassword);
            E savedEntity = repository.saveAndFlush(entity);
            return mapper.toDomain(savedEntity);
        } else {
            throw new InvalidDataException("Неверный пароль.");
        }
    }


    @Override
    @Transactional(rollbackOn =  Exception.class)
    public T delete(ID id) throws NotFoundException {
        E entity = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found."));
        repository.delete(entity);
        return mapper.toDomain(entity);
    }
}
