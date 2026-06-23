package mx.edu.cecyteo.soporte.dto.user;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserArray {
    private Integer id;
    private String name;
    private String username;
    private String email;
    private String area;
}
