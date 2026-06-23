package mx.edu.cecyteo.soporte.model.ticket;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.cecyteo.soporte.dto.ticket.TicketDto;
import mx.edu.cecyteo.soporte.model.catalogs.ServiceType;
import mx.edu.cecyteo.soporte.model.device.Device;
import mx.edu.cecyteo.soporte.model.users.User;
import mx.edu.cecyteo.soporte.model.users.UserRol;
import org.eclipse.sisu.Nullable;

import javax.persistence.*;
import javax.validation.constraints.Null;
import java.util.Date;
import java.util.Set;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "ticket")
public class Ticket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @Column(name = "folio") private String folio;
    //@Column(name = "num_oficio") private String officialNumber;
    @Column(name = "fecha_entrada") private Date dateStart;
    @Column(name = "fecha_actual") private Date dateStatus;

    @Column(name = "incidencia") private String incidence;
    @Column(name = "comentario") private String observation;
    @Column(name = "prioridad") private Integer priority;
    @Column(name = "atendido") private String attendedBy;
    @Column(name = "proceso") private Integer process;
    @Column(name = "estatus") private Integer status;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "usuario_id") private User user;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "servicio_id") private ServiceType serviceType;
    @OneToMany(mappedBy = "ticket") Set<TicketUsers> users;
    @OneToMany(mappedBy = "ticket") Set<Maintenance> maintenance;
    public Ticket(TicketDto dto,String folio,User user, ServiceType serviceType){
        this.folio=folio;
        this.dateStart=dto.getStartDate();
        this.dateStatus=dto.getStartDate();
        this.incidence= dto.getIncidence();
        this.observation= dto.getObservation();
        this.priority= dto.getPriorityId();
        this.attendedBy= "Pendiente";
        this.process= dto.getProcess();
        this.user=user;
        this.serviceType=serviceType;
        this.status = 1;
    }

}
