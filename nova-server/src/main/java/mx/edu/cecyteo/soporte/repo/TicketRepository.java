package mx.edu.cecyteo.soporte.repo;

import mx.edu.cecyteo.soporte.model.ticket.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer> {
    Optional<Ticket> findByFolio(String folio);

    @Query("SELECT MAX(t.folio) " +
            "FROM Ticket t ")
    Integer getMaxFolio();
    Ticket findTopByOrderByIdDesc();
    //Integer countByFolio();
}
