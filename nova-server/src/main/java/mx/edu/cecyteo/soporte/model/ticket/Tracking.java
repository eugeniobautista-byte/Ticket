package mx.edu.cecyteo.soporte.model.ticket;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.Date;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "seguimiento")
public class Tracking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "ticket_id") private Ticket ticket;
    @Column(name = "estatus") private Integer status;
    @Column(name = "fecha") private Date date;
    @Column(name = "comentario") private String comment;
    public Tracking(Ticket ticket,Integer status, Date date, String comment){
        this.ticket=ticket;
        this.status=status;
        this.date=date;
        this.comment=comment;
    }
}
