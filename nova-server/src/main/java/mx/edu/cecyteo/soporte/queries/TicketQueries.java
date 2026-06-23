package mx.edu.cecyteo.soporte.queries;

import mx.edu.cecyteo.soporte.dto.ticket.TicketArray;
import mx.edu.cecyteo.soporte.dto.ticket.TicketDto;
import mx.edu.cecyteo.soporte.model.catalogs.ServiceType;
import mx.edu.cecyteo.soporte.model.device.Device;
import mx.edu.cecyteo.soporte.model.ticket.Maintenance;
import mx.edu.cecyteo.soporte.model.ticket.Ticket;
import mx.edu.cecyteo.soporte.model.ticket.Tracking;
import mx.edu.cecyteo.soporte.model.users.User;
import mx.edu.cecyteo.soporte.repo.MaintenanceRepository;
import mx.edu.cecyteo.soporte.repo.TicketRepository;
import mx.edu.cecyteo.soporte.repo.TrackingRepository;
import mx.edu.cecyteo.soporte.shared.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketQueries {
    @Autowired TicketRepository repository;
    @Autowired TrackingRepository trackingRepository;
    @Autowired MaintenanceRepository maintenanceRepository;
    public String generateFolio(){
        int next=1; //String newFolio;
        Ticket last=repository.findTopByOrderByIdDesc();
        if (last!=null){
            String lastFolio=last.getFolio();
            int number=Integer.parseInt(lastFolio.split("-")[1]);
            next=number+1;
        }
        return String.format("FOL-%04d",next);
    }
    public Ticket addNewTicket(TicketDto dto, Device device, User user, ServiceType serviceType){
        String newFolio=generateFolio();
        Ticket ticket =new Ticket(dto,newFolio,user,serviceType);
        ticket =repository.save(ticket);
        Maintenance maintenance= new Maintenance(ticket,device);
        maintenanceRepository.save(maintenance);
        //Tracking tracking= new Tracking(ticket,1,dto.getStartDate(),dto.getObservation());
        //trackingRepository.save(tracking);
        return ticket;
    }
    public Ticket addNewTicket2(TicketDto dto,User user, ServiceType serviceType){
        String newFolio=generateFolio();
        Ticket ticket =new Ticket(dto,newFolio,user,serviceType);
        //Tracking tracking= new Tracking(ticket,1,dto.getStartDate(),dto.getObservation());
        //trackingRepository.save(tracking);
        return repository.save(ticket);
    }
    public Ticket getTicketByFolio(String folio){
        return repository.findByFolio(folio).orElseThrow(()-> new AppException("Ticket no disponible"));
    }
    public Ticket getTicketById(Integer id){
        return repository.findById(id).orElseThrow(()-> new AppException("Ticket no disponible "+id));
    }
    public List<TicketArray> getAllTickets(){
        return repository.findAll()
                .stream().map(ti -> new TicketArray(ti.getId(), ti.getFolio(), ti.getDateStart(),
                        ti.getServiceType().getName(),ti.getPriority(),
                        ti.getUsers().isEmpty() ? "No asignado":
                        ti.getUsers().stream()
                        .map(ticketUsers->ticketUsers.getUser().getFullname()).collect(Collectors.joining(", ")),
                        ti.getStatus()))
                .collect(Collectors.toList());
    }
}
