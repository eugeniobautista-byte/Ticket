package mx.edu.cecyteo.soporte.model.ticket;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.cecyteo.soporte.model.users.User;

import javax.persistence.*;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "ticket_usuario")
public class TicketUsers {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "ticket_id") private Ticket ticket;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "usuario_id") private User user;
    public TicketUsers(Ticket ticket, User user){
        this.ticket=ticket;
        this.user=user;
    }
}
