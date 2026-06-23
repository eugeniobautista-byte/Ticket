package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.catalogs.Mark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarkRepository extends JpaRepository<Mark,Integer> {
    Integer countByName(String name);

}
