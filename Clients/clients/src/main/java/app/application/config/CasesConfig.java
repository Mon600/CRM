//package app.application.config;
//
//import app.application.cases.auth.base.UserAuthCases;
//import app.application.cases.user.base.UserCases;
//import app.application.cases.user.results.BaseUserResult;
//import app.application.cases.user.results.ClientResult;
//import app.application.mapper.base.UserCommandMapper;
//import app.application.mapper.base.UserResultMapper;
//import app.domain.model.AccessToken;
//import app.domain.model.Client;
//import app.domain.model.Employee;
//import app.domain.model.RefreshToken;
//import app.domain.port.notification.EmailSender;
//import app.domain.service.base.PasswordService;
//import app.domain.service.base.TokenService;
//import app.domain.service.base.UserService;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class CasesConfig {
//    @Bean
//    public UserAuthCases<Client> ClientAuthCases(
//            UserService<Client> userService,
//            TokenService<AccessToken> accessTokenService,
//            TokenService<RefreshToken> refreshTokenService,
//            PasswordService<Client> passwordService,
//            EmailSender emailSender,
//            UserCommandMapper<Client> userCommandMapper) {
//        return new UserAuthCases<>(
//                userService,
//                accessTokenService,
//                refreshTokenService,
//                passwordService,
//                emailSender,
//                userCommandMapper
//        );
//    }
//
//    @Bean
//    UserCases<Client, ClientResult> ClientCases(
//            UserService<Client> userService,
//            UserResultMapper<Client, ClientResult> resultMapper,
//            UserCommandMapper<Client> commandMapper) {
//        return new UserCases<>(
//                userService,
//                resultMapper,
//                commandMapper
//        );
//    }
//
//    @Bean
//    UserAuthCases<Employee> EmployeeAuthCases(
//            UserService<Employee> userService,
//            TokenService<AccessToken> accessTokenService,
//            TokenService<RefreshToken> refreshTokenService,
//            PasswordService<Employee> passwordService,
//            EmailSender emailSender,
//            UserCommandMapper<Employee> userCommandMapper
//    ) {
//        return new UserAuthCases<>(
//                userService,
//                accessTokenService,
//                refreshTokenService,
//                passwordService,
//                emailSender,
//                userCommandMapper
//        );
//    }
//
//    @Bean
//    UserCases<Employee, BaseUserResult> EmployeeCases(
//            UserService<Employee> userService,
//            UserResultMapper<Employee, BaseUserResult> resultMapper,
//            UserCommandMapper<Employee> commandMapper
//    ) {
//        return new UserCases<>(
//                userService,
//                resultMapper,
//                commandMapper
//        );
//    }
//
//}