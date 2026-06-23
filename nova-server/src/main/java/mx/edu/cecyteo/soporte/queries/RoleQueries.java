package mx.edu.cecyteo.soporte.queries;

import mx.edu.cecyteo.soporte.model.users.UserRol;
import mx.edu.cecyteo.soporte.repo.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleQueries {
    @Autowired private RoleRepository roleRepository;

    //public UserRol finByUser

}
