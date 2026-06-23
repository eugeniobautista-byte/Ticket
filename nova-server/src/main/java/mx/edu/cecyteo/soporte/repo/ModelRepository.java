package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.catalogs.Mark;
import mx.edu.cecyteo.soporte.model.catalogs.Models;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModelRepository extends JpaRepository<Models, Integer> {
    Integer countByName(String name);
    List<Models> findByMark(Mark mark);
}
