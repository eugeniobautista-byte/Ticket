package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.catalogs.Area;
import mx.edu.cecyteo.soporte.model.users.User;
import mx.edu.cecyteo.soporte.model.users.UserArea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserAreaRepository extends JpaRepository<UserArea, Integer> {
    Integer countByUser(User user);
    Optional<UserArea> findByUser(User user);

    List<UserArea> findByArea(Area area);
}
