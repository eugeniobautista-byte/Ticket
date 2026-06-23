package mx.edu.cecyteo.soporte.dto.catalogs;

import lombok.Data;
import lombok.NoArgsConstructor;
import mx.edu.cecyteo.soporte.model.catalogs.Mark;
import mx.edu.cecyteo.soporte.model.catalogs.Models;

@Data
@NoArgsConstructor
public class CatalogData {
    private Integer id;
    private String name;
    public CatalogData(Mark mark){
        this.id=mark.getId();
        this.name=mark.getName();
    }
    public CatalogData(Models models){
        this.id= models.getId();
        this.name=models.getName();
    }
}
