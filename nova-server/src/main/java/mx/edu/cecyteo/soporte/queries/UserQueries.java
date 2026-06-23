package mx.edu.cecyteo.soporte.queries;

import mx.edu.cecyteo.soporte.dto.device.DeviceArray;
import mx.edu.cecyteo.soporte.dto.user.UserArray;
import mx.edu.cecyteo.soporte.dto.user.UserData;
import mx.edu.cecyteo.soporte.model.catalogs.Area;
import mx.edu.cecyteo.soporte.model.users.Role;
import mx.edu.cecyteo.soporte.model.users.User;
import mx.edu.cecyteo.soporte.model.users.UserArea;
import mx.edu.cecyteo.soporte.model.users.UserRol;
import mx.edu.cecyteo.soporte.repo.UserAreaRepository;
import mx.edu.cecyteo.soporte.repo.UserRepository;
import mx.edu.cecyteo.soporte.repo.UserRolRepository;
import mx.edu.cecyteo.soporte.shared.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
public class UserQueries {
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private UserRolRepository userRolRepository;
    @Autowired private UserAreaRepository userAreaRepository;
    @Autowired private CatalogQueries catalogQueries;
    public User addNewUser(UserData data){
        Area area=catalogQueries.finAreaById(data.getAreaId());
        User user =new User(data,passwordEncoder.encode(data.getUsername()));
        user= userRepository.save(user);
        UserArea userArea= new UserArea(user,area);
        userAreaRepository.save(userArea);
        return user;
    }
    public User edituser(User user, UserData data){
        Area area=catalogQueries.finAreaById(data.getAreaId());
        user.editUser(data,passwordEncoder.encode(data.getUsername()));
        boolean exist =catalogQueries.existInArea(user);
        if(!exist){
            UserArea userArea= new UserArea(user,area);
            userAreaRepository.save(userArea);
        }else{
            UserArea userArea=getUserArea(user);
            userArea.editUseraArea(area);
        }
        //UserArea userArea= new UserArea(user,area);
        return userRepository.save(user);
    }
    public List<UserArray> getUsersAll(){
        return userRepository.findAll().stream().map(us -> new UserArray(us.getId(),us.getFullname(),us.getUsername(),us.getEmail(), us.getUserArea().stream().map(UserArea::getArea).map(Area::getName).collect(Collectors.toSet()).toString())).collect(Collectors.toList());
    }
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new AppException("Usuario no existe"));
    }

    public User getUserById(Integer userId) {
        return userRepository.findById(userId).orElseThrow(() -> new AppException("Usuario no encontrado"));
    }

    public boolean usernameExists(String username) {
        return userRepository.countByUsername(username) > 0;
    }

    public boolean ifUserIsActive(String username) {
        return userRepository.coutByUsernameIsActive(username) > 0;
    }
    /*
    public Integer getRolesIdByUser(User user) {
        return userRolRepository.findAll(user);
    }*/
    public Set<Integer> getRolesIdByUser(User user) {
        return user.getUserRol().stream().map(UserRol::getRole).map(Role::getId).collect(Collectors.toSet());
    }

    public UserArea getUserArea(User user){
        return userAreaRepository.findByUser(user).orElseThrow(()->new AppException("No tiene area asignada"));
    }
}
