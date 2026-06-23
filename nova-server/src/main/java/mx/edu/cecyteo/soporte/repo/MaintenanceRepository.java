package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.ticket.Maintenance;
import mx.edu.cecyteo.soporte.model.ticket.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance, Integer> {
    Integer countByTicket(Ticket ticket);
    Optional<Maintenance> findByTicket(Ticket ticket);
}
