package mx.edu.cecyteo.soporte.dto.ticket;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class TicketArray {
    private Integer id;
    private String folio;
    private Date startDate;
    private String serviceType;
    private Integer priority;
    private String operator;
    private Integer status;
}
