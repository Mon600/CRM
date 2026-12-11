package app.infrastructure.config;

import app.domain.model.AccessToken;
import app.domain.model.Client;
import app.domain.model.Employee;
import app.domain.model.RefreshToken;
import app.domain.port.redis.base.BaseRedisRepository;
import app.domain.port.repository.RefreshTokenRepository;
import app.domain.port.repository.base.BaseUserRepository;
import app.domain.port.security.PasswordHasher;
import app.domain.port.security.TokenProvider;
import app.domain.service.auth.AuthService;
import app.domain.service.base.*;
import app.domain.service.common.TokenServiceImpl;
import app.infrastructure.persistence.adapter.base.BaseUserRepositoryAdapter;
import app.infrastructure.persistence.entity.ClientEntity;
import app.infrastructure.persistence.entity.EmployeeEntity;
import app.infrastructure.persistence.jpa.ClientJpaRepository;
import app.infrastructure.persistence.jpa.EmployeeJpaRepository;
import app.infrastructure.persistence.mapper.BaseUserPersistenceMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {
    @Bean
    public BaseUserRepository<Client> clientRepository(
            BaseUserPersistenceMapper<Client, ClientEntity> mapper,
            ClientJpaRepository repository) {
        return new BaseUserRepositoryAdapter<>(repository, mapper);
    }

    @Bean
    public BaseUserRepository<Employee> employeeRepository(
            BaseUserPersistenceMapper<Employee, EmployeeEntity> mapper,
            EmployeeJpaRepository repository
    ) {
        return new BaseUserRepositoryAdapter<>(repository, mapper);
    }

    @Bean
    public TokenService<AccessToken> accessTokenService(TokenProvider<AccessToken> provider) {
        return new TokenServiceImpl<>(provider);
    }

    @Bean
    public TokenService<RefreshToken> refreshTokenService(TokenProvider<RefreshToken> provider) {
        return new TokenServiceImpl<>(provider);
    }

    @Bean
    public AuthService authService(
            TokenService<RefreshToken> refreshTokenService,
            TokenService<AccessToken> accessTokenService) {
        return new AuthService(refreshTokenService, accessTokenService);
    }

    @Bean
    public BasePasswordService<Client> clientPasswordService(
            BaseUserRepository<Client> clientRepository,
            RefreshTokenRepository refreshTokenRepository,
            @Qualifier("ResetTokenRedisRepository") BaseRedisRepository<String> redisRepository,
            PasswordHasher passwordHasher
            ) {
        String cachePrefix = "CLIENT_";
        return new BasePasswordService<>(
                clientRepository,
                refreshTokenRepository,
                redisRepository,
                passwordHasher,
                cachePrefix
        );
    }

    @Bean
    public BaseUserService<Client> clientService(
            PasswordService<Client> passwordService,
            BaseUserRepository<Client> repository,
            RefreshTokenRepository tokenRepository) {
        return new BaseUserService<>(passwordService, repository, tokenRepository);
    }

    @Bean
    public BasePasswordService<Employee> passwordService(
            BaseUserRepository<Employee> repository,
            RefreshTokenRepository refreshTokenRepository,
            @Qualifier("ResetTokenRedisRepository") BaseRedisRepository<String> redisRepository,
            PasswordHasher passwordHasher
    ) {
        String cachePrefix = "EMPLOYEE_";
        return new BasePasswordService<>(repository, refreshTokenRepository, redisRepository, passwordHasher, cachePrefix);
    }

    @Bean
    public UserService<Employee> employeeService(
            PasswordService<Employee> passwordService,
            BaseUserRepository<Employee> repository,
            RefreshTokenRepository tokenRepository) {
        return new BaseUserService<>(passwordService, repository, tokenRepository);
    }
}