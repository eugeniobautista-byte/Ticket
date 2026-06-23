package mx.edu.cecyteo.soporte.model.catalogs;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.cecyteo.soporte.dto.catalogs.CatalogData;

import javax.persistence.*;
import java.util.Set;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "marca")
public class Mark {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @Column(name = "marca") private String name;
    @OneToMany(mappedBy = "mark") Set<Models> models;
    public Mark(CatalogData data){
        this.name=data.getName();
    }
}
