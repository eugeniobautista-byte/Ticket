package mx.edu.cecyteo.soporte.dto.user;

import lombok.Data;
import lombok.NoArgsConstructor;
import mx.edu.cecyteo.soporte.model.users.User;

@Data
@NoArgsConstructor
public class UserData {
    private String name;
    private String username;
    private String email;
    private Integer areaId;
    public UserData(User user){
        this.name=user.getFullname();
        this.username=user.getUsername();
        this.email=user.getEmail();
        this.areaId=user.getUserArea().stream()
                .map(userArea -> userArea.getArea().getId())
                .findFirst().orElse(null);
    }
}
