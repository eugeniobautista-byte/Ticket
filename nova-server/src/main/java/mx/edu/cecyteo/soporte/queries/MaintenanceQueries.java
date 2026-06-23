package mx.edu.cecyteo.soporte.queries;

import mx.edu.cecyteo.soporte.model.ticket.Maintenance;
import mx.edu.cecyteo.soporte.model.ticket.Ticket;
import mx.edu.cecyteo.soporte.repo.MaintenanceRepository;
import mx.edu.cecyteo.soporte.shared.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MaintenanceQueries {
    @Autowired MaintenanceRepository maintenanceRepository;
    public boolean existMaintenance(Ticket ticket){
        return maintenanceRepository.countByTicket(ticket)>0;
    }
    public Maintenance getByTicket(Ticket ticket){
        return maintenanceRepository.findByTicket(ticket).orElseThrow(()->new AppException("No existe Mantenimiento"));
    }
}
