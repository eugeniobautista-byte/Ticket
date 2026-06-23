package mx.edu.cecyteo.soporte.queries;

import mx.edu.cecyteo.soporte.dto.catalogs.CatalogData;
import mx.edu.cecyteo.soporte.model.catalogs.Mark;
import mx.edu.cecyteo.soporte.repo.MarkRepository;
import mx.edu.cecyteo.soporte.shared.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MarkQueries {
    @Autowired
    private MarkRepository repository;

    public Mark addMark(CatalogData data){
        //System.out.println(data.getName());
        Mark mark=new Mark(data);
        return repository.save(mark);
    }
    public Mark editMark(Mark mark, CatalogData data){
        mark.setName(data.getName());
        return repository.save(mark);
    }
    public boolean markExits(String name){
        return repository.countByName(name)>0;
    }
    public Mark getById(Integer id){
        return repository.findById(id).orElseThrow(() -> new AppException("Marca no encontrada en la DB."));
    }
    public void deleteById(Mark mark){
        repository.delete(mark);
    }
}
