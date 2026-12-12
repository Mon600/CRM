# Микросервис авторизации и управления пользователями

## Архитектура и структура проекта
Архитектура: Чистая гексагональная архитектура(DDD)
```
app
│   Application.java
│
├───api
│   └───grpc <- Транспортный grpc слой
│       ├───advice
│       │       GlobalExceptionHandler.java
│       │
│       ├───endpoints
│       │   ├───base
│       │   │       AuthGrpcService.java
│       │   │       UserGrpcService.java
│       │   │
│       │   ├───client
│       │   │       ClientAuthGrpcServiceImpl.java
│       │   │       ClientGrpcServiceImpl.java
│       │   │
│       │   ├───employee
│       │   │       EmployeeAuthGrpcServiceImpl.java
│       │   │       EmployeeGrpcServiceImpl.java
│       │   │
│       │   └───token
│       │           TokenGrpcServiceImpl.java
│       │
│       ├───interceptor
│       │   │   AuthInterceptor.java
│       │   │   ValidateInterceptor.java
│       │   │
│       │   └───properties
│       │           AuthProperties.java
│       │           RbacProperties.java
│       │
│       ├───mapper
│       │   │   AuthGrpcMapper.java
│       │   │   ClientGrpcMapper.java
│       │   │   EmployeeGrpcMapper.java
│       │   │   TokenGrpcMapper.java
│       │   │
│       │   ├───base
│       │   │       BaseUserGrpcMapper.java
│       │   │
│       │   └───config
│       │           GrpcMapperConfig.java
│       │
│       └───support
│               ContextHelper.java
│
├───application <- Application слой (вызов бизнес-логики)
│   ├───cases
│   │   ├───auth
│   │   │   │   ClientAuthCases.java
│   │   │   │   EmployeeAuthCases.java
│   │   │   │
│   │   │   ├───base
│   │   │   │       UserAuthCases.java
│   │   │   │
│   │   │   └───commands
│   │   │           ChangePasswordCommand.java
│   │   │           LoginCommand.java
│   │   │           RegisterCommand.java
│   │   │           ResetPasswordCommand.java
│   │   │           ResetTokenCommand.java
│   │   │
│   │   ├───token
│   │   │   │   TokenCases.java
│   │   │   │
│   │   │   └───results
│   │   │           TokenPair.java
│   │   │
│   │   └───user
│   │       │   ClientCases.java
│   │       │   EmployeeCases.java
│   │       │
│   │       ├───base
│   │       │       UserCases.java
│   │       │
│   │       ├───commands
│   │       │       EditCommand.java
│   │       │
│   │       └───results
│   │               BaseUserResult.java
│   │               ClientResult.java
│   │
│   └───mapper
│       ├───base
│       │       UserCommandMapper.java
│       │       UserResultMapper.java
│       │
│       ├───client
│       │       ClientCommandMapper.java
│       │       ClientResultMapper.java
│       │
│       ├───config
│       │       ApplicationMapperConfig.java
│       │
│       └───employee
│               EmployeeCommandMapper.java
│               EmployeeResultMapper.java
│
├───domain <- Domain слой (бизнес-логика)
│   ├───exceptions
│   │       InvalidDataException.java
│   │       NotFoundException.java
│   │       PasswordMatchesException.java
│   │
│   ├───model
│   │   │   AccessToken.java
│   │   │   Client.java
│   │   │   Employee.java
│   │   │   RefreshToken.java
│   │   │   Role.java
│   │   │
│   │   └───base
│   │           BaseModel.java
│   │           BaseTokenModel.java
│   │           BaseUserModel.java
│   │
│   ├───port
│   │   ├───notification
│   │   │       EmailSender.java
│   │   │
│   │   ├───redis
│   │   │   └───base
│   │   │           BaseRedisRepository.java
│   │   │
│   │   ├───repository
│   │   │   │   RefreshTokenRepository.java
│   │   │   │
│   │   │   └───base
│   │   │           BaseRepository.java
│   │   │           BaseUserRepository.java
│   │   │
│   │   └───security
│   │           PasswordHasher.java
│   │           RefreshTokenProvider.java
│   │           TokenProvider.java
│   │
│   └───service
│       ├───auth
│       │       AuthService.java
│       │
│       ├───base
│       │       BasePasswordService.java
│       │       BaseUserService.java
│       │       PasswordService.java
│       │       RefreshTokenService.java
│       │       TokenService.java
│       │       UserService.java
│       │
│       └───common
│               RefreshTokenServiceImpl.java
│               TokenServiceImpl.java
│
└───infrastructure <- Инфраструктурный слой (Адаптеры, данные)
    ├───config
    │       RepositoryConfig.java
    │       ServiceConfig.java
    │
    ├───notification
    │   └───adapter
    │           EmailSenderAdapter.java
    │
    ├───persistence
    │   ├───adapter
    │   │   │   RefreshTokenRepositoryAdapter.java
    │   │   │   ResetTokenRedisRepository.java
    │   │   │
    │   │   └───base
    │   │           BaseRepositoryAdapter.java
    │   │           BaseUserRepositoryAdapter.java
    │   │
    │   ├───entity
    │   │   │   ClientEntity.java
    │   │   │   EmployeeEntity.java
    │   │   │   RefreshTokenEntity.java
    │   │   │
    │   │   └───base
    │   │           BaseEntity.java
    │   │           UserEntity.java
    │   │
    │   ├───jpa
    │   │   │   ClientJpaRepository.java
    │   │   │   EmployeeJpaRepository.java
    │   │   │   RefreshTokenJpaRepository.java
    │   │   │
    │   │   └───base
    │   │           EmailSearchableRepository.java
    │   │
    │   └───mapper
    │       │   BasePersistenceMapper.java
    │       │   BaseUserPersistenceMapper.java
    │       │   ClientPersistenceMapper.java
    │       │   CommonTypeMapper.java
    │       │   EmployeePersistenceMapper.java
    │       │   RefreshTokenPersistenceMapper.java
    │       │
    │       └───config
    │               PersistenceMapperConfig.java
    │
    ├───redis
    │   └───adapter
    │       │   AccessTokenRedisRepository.java
    │       │
    │       └───base
    │               BaseRedisAdapter.java
    │
    └───security
        ├───adapter
        │   │   AccessJwtProviderAdapter.java
        │   │   PasswordHasherAdapter.java
        │   │   RefreshJwtProviderAdapter.java
        │   │
        │   └───base
        │           BaseJwtProviderAdapter.java
        │
        └───config
                SecurityConfig.java
```