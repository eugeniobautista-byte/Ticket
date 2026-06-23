package mx.edu.cecyteo.soporte.controller;

import lombok.extern.log4j.Log4j;
import mx.edu.cecyteo.soporte.dto.device.DeviceArray;
import mx.edu.cecyteo.soporte.dto.ticket.TicketArray;
import mx.edu.cecyteo.soporte.dto.ticket.TicketDto;
import mx.edu.cecyteo.soporte.dto.ticket.TicketUsersDto;
import mx.edu.cecyteo.soporte.dto.ticket.UsersTicket;
import mx.edu.cecyteo.soporte.log.CatalogLogger;
import mx.edu.cecyteo.soporte.service.TicketService;
import mx.edu.cecyteo.soporte.shared.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket")
@Log4j
public class TicketController {
    String method="";
    @Autowired private TicketService service;
    @PostMapping("/addNewTicket")
    public ResponseEntity<?> addTicket(@LoggedUser UserSession userSession,
                                       @RequestBody TicketDto data) {
        method="addNewTicket";
        try {
            ///System.out.println("Datos:"+data);
            data = service.addNewTicket(data);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/getTicket/{id}")
    public ResponseEntity<?> getTicketData(@LoggedUser UserSession userSession,
                                           @PathVariable Integer id) {
        method="getTicketData";
        try {
            TicketDto data = service.getTicketData(id);
            //System.out.println(data);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/tickets")
    public ResponseEntity<?> getTickets(@LoggedUser UserSession userSession) {
        method="getTickets";
        try {
            List<TicketArray> tickets = service.getAllTickets();
            ///System.out.println(tickets);
            return CustomResponseEntity.OK(tickets);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/downloadPdf/{folio}")
    public ResponseEntity<?> downloadPdf(@LoggedUser UserSession userSession,
                                         @PathVariable String folio) {
        method="downloadPdf";
        try {
            CustomFile file = service.downloadPdf(folio);
            return CustomResponseEntity.OK(file);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @PostMapping("/assignUsers/{ticketId}")
    public ResponseEntity<?> addTicket(@LoggedUser UserSession userSession,
                                       @RequestBody TicketUsersDto content,
                                       @PathVariable Integer ticketId) {
        method="assignUsers";
        try {
            System.out.println("datos recibos:"+content);
            service.assignUserTicket(content, ticketId);
            return CustomResponseEntity.OK("Operador asignado correctamente");
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/getUserAssign/{id}")
    public ResponseEntity<?> getUserAssign(@LoggedUser UserSession userSession,
                                           @PathVariable Integer id) {
        method="getUserAssign";
        try {
            TicketUsersDto data = service.getUserAssign(id);
            System.out.println(data);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
}
