package mx.edu.cecyteo.soporte.controller;

import lombok.extern.log4j.Log4j;
import mx.edu.cecyteo.soporte.dto.user.UserArray;
import mx.edu.cecyteo.soporte.dto.user.UserData;
import mx.edu.cecyteo.soporte.log.CatalogLogger;
import mx.edu.cecyteo.soporte.service.UserService;
import mx.edu.cecyteo.soporte.shared.AppException;
import mx.edu.cecyteo.soporte.shared.CustomResponseEntity;
import mx.edu.cecyteo.soporte.shared.LoggedUser;
import mx.edu.cecyteo.soporte.shared.UserSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Log4j
public class UserController {
    @Autowired UserService service;
    String method="";
    @PostMapping("/addNewUser")
    public ResponseEntity<?> addUsers(@LoggedUser UserSession userSession,
                                       @RequestBody UserData data) {
        method="addNewUser";
        try {
            service.addNewuser(data);
            return CustomResponseEntity.OK("EXITO");
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/users")
    public ResponseEntity<?> getUsers(@LoggedUser UserSession userSession) {
        method="getUsers";
        try {
            List<UserArray> users = service.getAllUsers();
            return CustomResponseEntity.OK(users);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/getUser/{username}")
    public ResponseEntity<?> getUserData(@LoggedUser UserSession userSession,
                                           @PathVariable String username) {
        method="getUserData";
        try {
            UserData data = service.getUserData(username);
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
    @PostMapping("/editUser/{username}")
    public ResponseEntity<?> editUser(@LoggedUser UserSession userSession,
                                        @RequestBody UserData data,
                                        @PathVariable String username) {
        method="editUser";
        try {
            data = service.editUser(data,username);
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
