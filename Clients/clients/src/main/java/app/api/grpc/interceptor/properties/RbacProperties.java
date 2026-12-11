package app.api.grpc.interceptor.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@Getter
@Setter
@ConfigurationProperties(prefix = "grpc.auth")
public class RbacProperties {
    private Set<String> employeesOnlyMethods = Set.of();
}