package app.security.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@ConfigurationProperties(prefix = "grpc.auth")
public class AuthProperties {
    private Set<String> publicMethods = Set.of();

    public Set<String> getPublicMethods() { return publicMethods; }
    public void setPublicMethods(Set<String> publicMethods) { this.publicMethods = publicMethods; }
}
