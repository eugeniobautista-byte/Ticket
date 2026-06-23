package mx.edu.cecyteo.soporte.model.users;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.cecyteo.soporte.model.catalogs.Area;

import javax.persistence.*;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "usuario_area")
public class UserArea {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "usuario_id") private User user;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "area_id") private Area area;
    public UserArea(User user, Area area){
        this.user=user;
        this.area=area;
    }
    public void editUseraArea(Area area){
        this.area=area;
    }
}
