package mx.edu.cecyteo.soporte.model.users;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.cecyteo.soporte.dto.user.UserData;

import javax.persistence.*;
import java.util.Set;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "usuario")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @Column(name = "username") private String username;
    @Column(name = "password") private String password;
    @Column(name = "email") private String email;
    @Column(name = "nombre") private String fullname;

    @OneToMany(mappedBy = "user") Set<UserRol> userRol;
    @OneToMany(mappedBy = "user") Set<UserArea> userArea;

    public User(UserData data, String password){
        this.username=data.getUsername();
        this.fullname=data.getName();
        this.email= data.getEmail();
        this.password=password;
    }
    public void editUser(UserData data, String newpassword){
        this.username=data.getUsername();
        this.fullname=data.getName();
        this.email= data.getEmail();
        this.password=newpassword;
    }

}
