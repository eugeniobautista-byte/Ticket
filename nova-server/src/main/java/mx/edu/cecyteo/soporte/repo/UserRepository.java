package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);

    Integer countByUsername(String username);

    @Query("SELECT COUNT(u) " +
            "FROM User u " +
            "WHERE u.username = :username")
    Integer coutByUsernameIsActive(String username);
}
