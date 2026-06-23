package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.ticket.Tracking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrackingRepository extends JpaRepository<Tracking, Integer> {
}
