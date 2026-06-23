package mx.edu.cecyteo.soporte.service;

import mx.edu.cecyteo.soporte.dto.device.DeviceArray;
import mx.edu.cecyteo.soporte.dto.device.DeviceData;
import mx.edu.cecyteo.soporte.model.catalogs.Models;
import mx.edu.cecyteo.soporte.model.device.Device;
import mx.edu.cecyteo.soporte.queries.DeviceQueries;
import mx.edu.cecyteo.soporte.queries.ModelQueries;
import mx.edu.cecyteo.soporte.shared.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceService {
    @Autowired private ModelQueries modelQueries;
    @Autowired private DeviceQueries deviceQueries;
    public List<DeviceArray> getAllDevice(){
        List<DeviceArray> result=new ArrayList<>();
        result=deviceQueries.getAllDevice();
        return result;
    }
    public DeviceData addNewDevice(DeviceData data){
        Models model = modelQueries.getById(data.getModelId());
        Device device = deviceQueries.addNewDevice(data,model);
        return new DeviceData(device);
    }
    public DeviceData getDeviceData (Integer id){
        Device device=deviceQueries.findByid(id);
        return new DeviceData(device);
    }

    public DeviceData editDevice(DeviceData data,Integer id){
        //Models model =modelQueries.getById(id);
        Device device=deviceQueries.findByid(id);
        if (device.getName().equalsIgnoreCase(data.getName())){
            data.setName(device.getName());
        }else{
            boolean exists=deviceQueries.exitsDevice(data.getName());
            if(exists)throw new AppException("El equipo ya se encuentra registrado");
        }
        device=deviceQueries.editDevice(device,data);
        return new DeviceData(device);
    }
    public void deleteModel(Integer id){
        Device device=deviceQueries.findByid(id);
        deviceQueries.deleteById(device);
    }
}
