package mx.edu.cecyteo.soporte.queries;

import mx.edu.cecyteo.soporte.dto.catalogs.CatalogList;
import mx.edu.cecyteo.soporte.model.catalogs.Area;
import mx.edu.cecyteo.soporte.model.catalogs.Mark;
import mx.edu.cecyteo.soporte.model.catalogs.ServiceType;
import mx.edu.cecyteo.soporte.model.users.User;
import mx.edu.cecyteo.soporte.model.users.UserArea;
import mx.edu.cecyteo.soporte.repo.*;
import mx.edu.cecyteo.soporte.shared.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CatalogQueries {
    @Autowired private MarkRepository repository;
    @Autowired private ModelRepository modelRepository;
    @Autowired private AreaRepository areaRepository;
    @Autowired private UserAreaRepository userAreaRepository;
    @Autowired private ServiceTypeRepository serviceTypeRepository;
    public List<CatalogList> getMarks(){
        return repository.findAll()
                .stream().map(mark -> new CatalogList(mark.getId(),mark.getName()))
                .collect(Collectors.toList());
    }
    public List<CatalogList> getModels(Mark mark){
        return modelRepository.findByMark(mark)
                .stream().map(models -> new CatalogList(models.getId(),models.getName()))
                .collect(Collectors.toList());
    }
    public List<CatalogList> getAreas(){
        return areaRepository.findAll()
                .stream().map(area -> new CatalogList(area.getId(),area.getName()))
                .collect(Collectors.toList());
    }
    public Area finAreaById(Integer id){
        return areaRepository.findById(id).orElseThrow(()->new AppException("No se encontro area en la BD"));
    }
    public boolean existInArea(User user){
        return userAreaRepository.countByUser(user)>0;
    }
    public List<CatalogList> getServiceType(){
        return serviceTypeRepository.findAll()
                .stream().map(serv -> new CatalogList(serv.getId(),serv.getName()))
                .collect(Collectors.toList());
    }
    public List<CatalogList> getUsersArea(Area area){
        return userAreaRepository.findByArea(area)
                .stream().map(us -> new CatalogList(us.getUser().getId(),us.getUser().getFullname()+"-"+us.getUser().getUsername()))
                .collect(Collectors.toList());
    }
    public ServiceType findServiceById(Integer id){
        return serviceTypeRepository.findById(id).orElseThrow(()->new AppException("No se Encontro tipo servicio en la BD"));
    }
}
