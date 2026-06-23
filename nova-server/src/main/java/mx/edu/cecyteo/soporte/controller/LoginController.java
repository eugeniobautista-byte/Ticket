package mx.edu.cecyteo.soporte.controller;

import lombok.extern.log4j.Log4j;
import mx.edu.cecyteo.soporte.dto.LoginRequest;
import mx.edu.cecyteo.soporte.log.LoginLogger;
import mx.edu.cecyteo.soporte.service.LoginService;
import mx.edu.cecyteo.soporte.shared.AppException;
import mx.edu.cecyteo.soporte.shared.CustomResponseEntity;
import mx.edu.cecyteo.soporte.shared.LoggedUser;
import mx.edu.cecyteo.soporte.shared.UserSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Log4j
@CrossOrigin
public class LoginController {
    @Autowired private LoginService loginService;

     @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            String jwtToken = loginService.loginUser(loginRequest);
            return CustomResponseEntity.OK(jwtToken);
        } catch (AppException exception) {
            LoginLogger.login(log, exception.getMessage(), loginRequest);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            LoginLogger.login(log, exception.toString(), loginRequest);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
     }

    @GetMapping("/userProfile")
    public ResponseEntity<?> getUserProfile(@LoggedUser UserSession userSession) {
        try {
            String username = null;
            if (userSession != null) username = userSession.getUsername();
            Map<String, Object> userProfile = loginService.getUserProfile(username);
            return CustomResponseEntity.OK(userProfile);
        } catch (AppException exception) {
            LoginLogger.userProfile(log, exception.getMessage(), userSession);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            LoginLogger.userProfile(log, exception.toString(), userSession);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
}
