package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.device.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceRepository extends JpaRepository<Device,Integer> {
    Integer countByName(String name);
}
