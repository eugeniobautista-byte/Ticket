package mx.edu.cecyteo.soporte.queries;

import mx.edu.cecyteo.soporte.dto.catalogs.CatalogData;
import mx.edu.cecyteo.soporte.model.catalogs.Mark;
import mx.edu.cecyteo.soporte.model.catalogs.Models;
import mx.edu.cecyteo.soporte.repo.ModelRepository;
import mx.edu.cecyteo.soporte.shared.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ModelQueries {
    @Autowired ModelRepository repository;
    public Models addModel(CatalogData data,Mark mark){
        Models model=new Models(data,mark);
        return repository.save(model);
    }
    public Models editModel(Models model, CatalogData data){
        model.setName(data.getName());
        return repository.save(model);
    }
    public boolean modelExits(String name){
        return repository.countByName(name)>0;
    }
    public Models getById(Integer id){
        return repository.findById(id).orElseThrow(() -> new AppException("Modelo no encontrada en la DB."));
    }
    public void deleteById(Models model){
        repository.delete(model);
    }
}
