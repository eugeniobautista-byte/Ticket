package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.users.UserRol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRolRepository extends JpaRepository <UserRol, Integer> {

}
