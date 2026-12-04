package app.datalayer.repository;

import app.datalayer.interfaces.UserEntityInterface;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Optional;

@NoRepositoryBean
public interface EmailSearchableRepository<E extends UserEntityInterface, ID> extends JpaRepository<E, ID> {
    Optional<E> findByEmail(String email);
}
