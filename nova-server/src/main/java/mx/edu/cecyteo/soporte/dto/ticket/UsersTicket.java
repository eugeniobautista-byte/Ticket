package mx.edu.cecyteo.soporte.dto.ticket;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mx.edu.cecyteo.soporte.model.ticket.TicketUsers;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsersTicket {
    private Integer id;
    private String name;

    public UsersTicket(TicketUsers ticketUsers) {
        this.id= ticketUsers.getUser().getId();
        this.name=ticketUsers.getUser().getFullname();
    }
}
