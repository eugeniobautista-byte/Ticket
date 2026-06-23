package mx.edu.cecyteo.soporte.service;

import mx.edu.cecyteo.soporte.dto.user.UserArray;
import mx.edu.cecyteo.soporte.dto.user.UserData;
import mx.edu.cecyteo.soporte.model.users.User;
import mx.edu.cecyteo.soporte.queries.UserQueries;
import mx.edu.cecyteo.soporte.shared.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    @Autowired UserQueries queries;
    public List<UserArray> getAllUsers(){
        List<UserArray> result =new ArrayList<>();
        result=queries.getUsersAll();
        return result;
    }
    public void addNewuser(UserData data){
        queries.addNewUser(data);
        //return new UserData(user);
    }
    public UserData editUser(UserData data,String username){
        User user=queries.getUserByUsername(username);
        if (user.getUsername().equalsIgnoreCase(data.getUsername())){
            data.setUsername(user.getUsername());
        }else{
            boolean exists=queries.usernameExists(data.getUsername());
            if(exists)throw new AppException("El usuario ya se encuentra registrado");
        }
        user=queries.edituser(user,data);
        return new UserData(user);
    }
    public UserData getUserData (String username){
        User user=queries.getUserByUsername(username);
        return new UserData(user);
    }
}
