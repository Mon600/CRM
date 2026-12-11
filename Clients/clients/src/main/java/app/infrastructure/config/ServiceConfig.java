package app.infrastructure.config;

import app.domain.model.AccessToken;
import app.domain.model.Client;
import app.domain.model.Employee;
import app.domain.model.RefreshToken;
import app.domain.port.redis.base.BaseRedisRepository;
import app.domain.port.repository.ClientRepository;
import app.domain.port.repository.EmployeeRepository;
import app.domain.port.repository.RefreshTokenRepository;
import app.domain.port.security.PasswordHasher;
import app.domain.port.security.TokenProvider;
import app.domain.service.base.TokenService;
import app.domain.service.base.UserService;
import app.domain.service.impl.auth.AuthService;
import app.domain.service.impl.client.ClientPasswordService;
import app.domain.service.impl.client.ClientService;
import app.domain.service.impl.common.TokenServiceImpl;
import app.domain.service.impl.employee.EmployeePasswordService;
import app.domain.service.impl.employee.EmployeeService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {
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
    public ClientPasswordService clientPasswordService(
            ClientRepository clientRepository,
            RefreshTokenRepository refreshTokenRepository,
            @Qualifier("ResetTokenRedisRepository") BaseRedisRepository<String> redisRepository,
            PasswordHasher passwordHasher
            ) {
        return new ClientPasswordService(
                clientRepository,
                refreshTokenRepository,
                redisRepository,
                passwordHasher
        );
    }

    @Bean
    public UserService<Client> clientService(
            ClientPasswordService passwordService,
            ClientRepository repository,
            RefreshTokenRepository tokenRepository) {
        return new ClientService(repository, tokenRepository, passwordService);
    }

    @Bean
    public EmployeePasswordService employeePasswordService(
            EmployeeRepository employeeRepository,
            RefreshTokenRepository refreshTokenRepository,
            @Qualifier("ResetTokenRedisRepository") BaseRedisRepository<String> redisRepository,
            PasswordHasher passwordHasher
    ) {
        return new EmployeePasswordService(employeeRepository, refreshTokenRepository, redisRepository, passwordHasher);
    }

    @Bean
    public UserService<Employee> employeeService(
            EmployeePasswordService passwordService,
            EmployeeRepository repository,
            RefreshTokenRepository tokenRepository) {
        return new EmployeeService(repository, passwordService, tokenRepository);
    }
}