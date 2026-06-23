package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.catalogs.Area;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AreaRepository extends JpaRepository<Area, Integer> {
}
