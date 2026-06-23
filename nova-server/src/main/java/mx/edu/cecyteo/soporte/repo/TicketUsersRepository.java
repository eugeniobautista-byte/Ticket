package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.ticket.TicketUsers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketUsersRepository extends JpaRepository<TicketUsers,Integer> {
}
