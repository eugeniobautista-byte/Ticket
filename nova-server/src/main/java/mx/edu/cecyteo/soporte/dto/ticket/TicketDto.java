package mx.edu.cecyteo.soporte.dto.ticket;

import lombok.Data;
import lombok.NoArgsConstructor;
import mx.edu.cecyteo.soporte.model.device.Device;
import mx.edu.cecyteo.soporte.model.ticket.Ticket;
import mx.edu.cecyteo.soporte.shared.AppException;

import java.util.Date;

@Data
@NoArgsConstructor
public class TicketDto {
    private Date startDate;
    private String folio;
    private String incidence;
    private String observation;
    private Integer priorityId;
    private String attendedBy;
    private Integer process;
    private Integer userId;
    private Integer deviceId;
    private Integer serviceId;
    private Integer status;
    private Integer areaId;
    public TicketDto(Ticket ticket, Integer deviceId){
        this.startDate=ticket.getDateStart();
        this.folio= ticket.getFolio();
        this.incidence= ticket.getIncidence();
        this.observation= ticket.getObservation();
        this.priorityId =ticket.getPriority();
        this.attendedBy=ticket.getAttendedBy();
        this.process= ticket.getProcess();
        this.userId=ticket.getUser().getId();
        this.areaId=ticket.getUser().getUserArea().stream().map(userArea -> userArea.getArea().getId()).findFirst().orElseThrow(() -> new AppException("No tiene area asignado"));
        this.serviceId=ticket.getServiceType().getId();
        this.status= ticket.getStatus();
        this.deviceId=deviceId == null ? 0:deviceId;
    }
}
