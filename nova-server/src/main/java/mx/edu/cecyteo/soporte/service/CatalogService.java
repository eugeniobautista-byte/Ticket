package mx.edu.cecyteo.soporte.service;

import mx.edu.cecyteo.soporte.dto.catalogs.CatalogData;
import mx.edu.cecyteo.soporte.dto.catalogs.CatalogList;
import mx.edu.cecyteo.soporte.model.catalogs.Area;
import mx.edu.cecyteo.soporte.model.catalogs.Mark;
import mx.edu.cecyteo.soporte.model.catalogs.Models;
import mx.edu.cecyteo.soporte.model.device.Device;
import mx.edu.cecyteo.soporte.queries.CatalogQueries;
import mx.edu.cecyteo.soporte.queries.DeviceQueries;
import mx.edu.cecyteo.soporte.queries.MarkQueries;
import mx.edu.cecyteo.soporte.queries.ModelQueries;
import mx.edu.cecyteo.soporte.shared.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CatalogService {
    @Autowired private CatalogQueries queries;
    @Autowired private MarkQueries markQueries;
    @Autowired private ModelQueries modelQueries;
    @Autowired private DeviceQueries deviceQueries;
    public List<CatalogList> getMarks(){
        List<CatalogList> marks=new ArrayList<>();
        marks =queries.getMarks();
        return marks;
    }
    public CatalogData addNewMark(CatalogData data){
        Mark mark=markQueries.addMark(data);
        return new CatalogData(mark);
    }
    public CatalogData editMark(CatalogData data,Integer id){
        Mark mark =markQueries.getById(id);
        if (mark.getName().equalsIgnoreCase(data.getName())){
            data.setName(mark.getName());
        }else{
            boolean exists=markQueries.markExits(data.getName());
            if(exists)throw new AppException("La marca ya se encuentra registrada");
        }
        mark=markQueries.editMark(mark,data);
        return new CatalogData(mark);
    }
    public CatalogData getMarkData (Integer id){
        Mark mark=markQueries.getById(id);
        return new CatalogData(mark);
    }
    public void deleteMark(Integer id){
        Mark mark=markQueries.getById(id);
        markQueries.deleteById(mark);
    }
    //fun modelos
    public CatalogData addNewModels(CatalogData data, Integer id){
        Mark mark=markQueries.getById(id);
        Models models=modelQueries.addModel(data,mark);
        return new CatalogData(models);
    }
    public List<CatalogList> getModels(Integer id){
        Mark mark=markQueries.getById(id);
        List<CatalogList> models =new ArrayList<>();
        models =queries.getModels(mark);
        return models;
    }
    public CatalogData getModelData (Integer id){
        Models model =modelQueries.getById(id);
        return new CatalogData(model);
    }

    public CatalogData editModel(CatalogData data,Integer id){
        Models model =modelQueries.getById(id);
        //System.out.println("ID:"+id+" Nuevo registro");
        if (model.getName().equalsIgnoreCase(data.getName())){
            data.setName(model.getName());
        }else{
            boolean exists=modelQueries.modelExits(data.getName());
            if(exists)throw new AppException("El modelo ya se encuentra registrada");
        }
        model=modelQueries.editModel(model,data);
        return new CatalogData(model);
    }
    public void deleteModel(Integer id){
        Models model=modelQueries.getById(id);
        modelQueries.deleteById(model);
    }
    public void deleteDevice(Integer id){
        Device device=deviceQueries.findByid(id);
        deviceQueries.deleteById(device);
    }
    public List<CatalogList> getAreas(){
        List<CatalogList> area=new ArrayList<>();
        area =queries.getAreas();
        return area;
    }
    public List<CatalogList> getServiceType(){
        List<CatalogList> services=new ArrayList<>();
        services =queries.getServiceType();
        return services;
    }
    public List<CatalogList> getUserArea(Integer id){
        Area area=queries.finAreaById(id);
        List<CatalogList> users =new ArrayList<>();
        users =queries.getUsersArea(area);
        return users;
    }
}
