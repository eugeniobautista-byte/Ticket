package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.catalogs.ServiceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceTypeRepository extends JpaRepository<ServiceType, Integer> {

}
