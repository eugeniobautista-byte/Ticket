package mx.edu.cecyteo.soporte.model.ticket;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.cecyteo.soporte.model.device.Device;

import javax.persistence.*;
import java.util.Date;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "mantenimiento")
public class Maintenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @Column(name = "fecha_entrada") private Date dateStart;
    @Column(name = "fecha_salida") private Date dateStatus;
    @Column(name = "solucion") private String solution;
    @Column(name = "num_oficio") private String officialNumber;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "equipo_id") private Device device;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "ticket_id") private Ticket ticket;
    public Maintenance(Ticket ticket,Device device){
        this.ticket=ticket;
        this.device=device;
    }
}
