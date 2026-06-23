package mx.edu.cecyteo.soporte.dto.ticket;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mx.edu.cecyteo.soporte.model.ticket.Ticket;
import mx.edu.cecyteo.soporte.shared.AppException;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TicketUsersDto {
    private Integer ticketId;
    private List<Integer> users;

    public TicketUsersDto(Ticket ticket, List<Integer> users){
        this.ticketId=ticket.getId();
        this.users=users;
    }
}

