package mx.edu.cecyteo.soporte.service;

import mx.edu.cecyteo.soporte.business.ResourcesService;
import mx.edu.cecyteo.soporte.business.ticketPdf.TicketPdf;
import mx.edu.cecyteo.soporte.business.ticketPdf.TicketResources;
import mx.edu.cecyteo.soporte.dto.ticket.TicketArray;
import mx.edu.cecyteo.soporte.dto.ticket.TicketDto;
import mx.edu.cecyteo.soporte.dto.ticket.TicketUsersDto;
import mx.edu.cecyteo.soporte.dto.ticket.UsersTicket;
import mx.edu.cecyteo.soporte.model.catalogs.ServiceType;
import mx.edu.cecyteo.soporte.model.device.Device;
import mx.edu.cecyteo.soporte.model.ticket.Maintenance;
import mx.edu.cecyteo.soporte.model.ticket.Ticket;
import mx.edu.cecyteo.soporte.model.ticket.TicketUsers;
import mx.edu.cecyteo.soporte.model.users.User;
import mx.edu.cecyteo.soporte.queries.*;
import mx.edu.cecyteo.soporte.repo.TicketUsersRepository;
import mx.edu.cecyteo.soporte.shared.CustomFile;
import mx.edu.cecyteo.soporte.shared.CustomFileExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class TicketService {
    @Autowired private TicketQueries ticketQueries;
    @Autowired private DeviceQueries deviceQueries;
    @Autowired private UserQueries userQueries;
    @Autowired private CatalogQueries catalogQueries;
    @Autowired private MaintenanceQueries maintenanceQueries;
    @Autowired private ResourcesService resourcesService;
    @Autowired private TicketUsersRepository ticketUsersRepository;
    public TicketDto addNewTicket(TicketDto dto){
        User user= userQueries.getUserById(dto.getUserId());
        ServiceType serviceType=catalogQueries.findServiceById(dto.getServiceId());
        Ticket ticket;
        if (dto.getDeviceId()==null){
            ticket=ticketQueries.addNewTicket2(dto,user,serviceType);
        }else{
            Device device= deviceQueries.findByid(dto.getDeviceId());
            ticket=ticketQueries.addNewTicket(dto,device,user,serviceType);
        }
        return new TicketDto(ticket,dto.getDeviceId());
    }
    public TicketDto getTicketData(Integer id){

        Ticket ticket=ticketQueries.getTicketById(id);
        boolean existMain=maintenanceQueries.existMaintenance(ticket);
        ////Maintenance maintenance=null;
        Integer deviceId=null;
        if (existMain){
            Maintenance maintenance=maintenanceQueries.getByTicket(ticket);
            deviceId=maintenance.getDevice().getId();
        }
        //Maintenance maintenance=maintenanceQueries.getByTicket(ticket);
        ///Integer deviceId=maintenance.getDevice().getId();
        return new TicketDto(ticket, deviceId);
    }
    public List<TicketArray> getAllTickets(){
        List<TicketArray> result=new ArrayList<>();
        result=ticketQueries.getAllTickets();
        return result;
    }
    public CustomFile downloadPdf(String folio) {
        Ticket ticket=ticketQueries.getTicketByFolio(folio);
        String filename = ticket.getFolio();
        //byte[] pdfBytes = getPdfBytes(ticket);

        TicketResources ticketResources = resourcesService.getTicketResources();
        byte[] pdfBytes = TicketPdf.generatePdf(ticketResources,ticket);
        String pdfBase64 = Base64.getEncoder().encodeToString(pdfBytes);
        //registroFestivalData.setPdfBase64(pdfBase64);

        return new CustomFile(pdfBytes, filename, CustomFileExtension.PDF);
    }
    /*
    private byte[] getPdfBytes(Ticket ticket) {
        byte[] pdfBytes = null;
            EndingPdfData pdfData = EndingCertificateFunctions.generatePdfData(xmlBytes, sinemsDate, isPortability, periodData,profileCareer);
            pdfBytes = endingCertificatePdfService.generatePdf(pdfData);
        return pdfBytes;
    }*/
    public void assignUserTicket(TicketUsersDto data, Integer ticketId){
        Ticket ticket=ticketQueries.getTicketById(ticketId);
        Set<TicketUsers> existentUsers = ticket.getUsers();
        if (existentUsers.size() != 0) ticketUsersRepository.deleteAll(existentUsers);
        List<TicketUsers> ticketUsers =new ArrayList<>();

        for (Integer row: data.getUsers()){
            User user = userQueries.getUserById(row.intValue());
            TicketUsers ticketUser = new TicketUsers(ticket,user);
            ticketUsers.add(ticketUser);
        }
        ticketUsersRepository.saveAll(ticketUsers);
    }
    public TicketUsersDto getUserAssign(Integer id){

        Ticket ticket=ticketQueries.getTicketById(id);
        //Set<TicketUsers> existentUsers = ticket.getUsers();

        //List<TicketUsers> userList=new ArrayList<>(existentUsers);
        //userList.sort(Comparator.comparing(TicketUsers::getId));
        Set<TicketUsers> existentUsers = ticket.getUsers();
        List<TicketUsers> userList=new ArrayList<>(existentUsers);
        userList.sort(Comparator.comparing(TicketUsers::getId));

        //List<Integer> users=userList.stream()
         //       .map(UsersTicket::new)
           //     .collect(Collectors.toList());
        List<Integer> users=userList.stream()
                .map(TicketUsers::getUser).map(User::getId)
                .collect(Collectors.toList());

        return new TicketUsersDto(ticket, users);
    }
}
