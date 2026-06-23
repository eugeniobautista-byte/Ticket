package mx.edu.cecyteo.soporte.model.catalogs;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.cecyteo.soporte.dto.catalogs.CatalogData;
import mx.edu.cecyteo.soporte.model.device.Device;

import javax.persistence.*;
import java.util.Set;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "modelo")
public class Models {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @Column(name = "nombre") private String name;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "marca_id") private Mark mark;
    @OneToMany(mappedBy = "models") Set<Device> device;
    public Models(CatalogData data,Mark mark){
        this.name=data.getName();
        this.mark=mark;
    }
}
