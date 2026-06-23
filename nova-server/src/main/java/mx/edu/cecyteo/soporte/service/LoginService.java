package mx.edu.cecyteo.soporte.service;

import mx.edu.cecyteo.soporte.config.JwtTokenProvider;
import mx.edu.cecyteo.soporte.dto.LoginRequest;
import mx.edu.cecyteo.soporte.dto.UserProfile;
import mx.edu.cecyteo.soporte.model.users.User;
import mx.edu.cecyteo.soporte.queries.UserQueries;
import mx.edu.cecyteo.soporte.shared.AppException;
import mx.edu.cecyteo.soporte.shared.Messages;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Service
public class LoginService {
    @Autowired private UserQueries userQueries;
    @Autowired private JwtTokenProvider tokenProvider;
    @Autowired private AuthenticationManager authenticationManager;

    public String loginUser(LoginRequest loginRequest) {
        boolean usernameExists = userQueries.usernameExists(loginRequest.getUsername());
        if (!usernameExists) throw new AppException(Messages.user_wrongUsername);
        boolean isActive = userQueries.ifUserIsActive(loginRequest.getUsername());
        if (!isActive) throw new AppException("Esta cuenta ha caducado.");

        try {
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());
            Authentication authentication = authenticationManager.authenticate(authenticationToken);
            SecurityContextHolder.getContext().setAuthentication(authentication);
            return tokenProvider.generateToken(authentication);
        } catch (BadCredentialsException exception) {
            throw new AppException(Messages.user_wrongPassword);
        }
    }

    public Map<String, Object> getUserProfile(String username) {
        Map<String, Object> response = new HashMap<>();
        if (username == null) return response;

        User user = userQueries.getUserByUsername(username);

        UserProfile userProfile = new UserProfile(user);
        //Integer roles = userQueries.getRolesIdByUser(user);
        Set<Integer> roles = userQueries.getRolesIdByUser(user);
        response.put("userProfile", userProfile);
        response.put("roles", roles);

        return response;
    }
}
