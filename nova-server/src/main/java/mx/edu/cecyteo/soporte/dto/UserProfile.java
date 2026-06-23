package mx.edu.cecyteo.soporte.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mx.edu.cecyteo.soporte.model.users.User;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {
    private String curp;
    private String name;

    public UserProfile(User user) {
        this.curp = user.getUsername();
        this.name = user.getFullname();
    }
}
