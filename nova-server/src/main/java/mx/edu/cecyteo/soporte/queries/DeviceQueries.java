package mx.edu.cecyteo.soporte.queries;

import mx.edu.cecyteo.soporte.dto.device.DeviceArray;
import mx.edu.cecyteo.soporte.dto.device.DeviceData;
import mx.edu.cecyteo.soporte.model.catalogs.Models;
import mx.edu.cecyteo.soporte.model.device.Device;
import mx.edu.cecyteo.soporte.repo.DeviceRepository;
import mx.edu.cecyteo.soporte.repo.ModelRepository;
import mx.edu.cecyteo.soporte.shared.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeviceQueries {
    @Autowired DeviceRepository repository;
    @Autowired ModelRepository modelRepository;
    public Device addNewDevice(DeviceData data, Models model){
        Device device=new Device(data,model);
        return repository.save(device);
    }
    public Device editDevice(Device device,DeviceData data){
        Models models= modelRepository.findById(data.getModelId()).orElseThrow(()->new AppException("Modelo no encontrado"));
        device.editDevice(data,models);
        return repository.save(device);
    }
    public boolean exitsDevice(String name){
        return repository.countByName(name)>0;
    }
    public Device findByid(Integer id){
        return repository.findById(id).orElseThrow(()->new AppException("Equipo no encontrado"));
    }
    public void deleteById(Device device){
        repository.delete(device);
    }
    public List<DeviceArray> getAllDevice(){
        return repository.findAll()
                .stream().map(de -> new DeviceArray(de.getId(),de.getName(), de.getSerialNumber(), de.getInventoryNumber(),de.getModels().getMark().getName()+"-"+de.getModels().getName()))
                .collect(Collectors.toList());
    }
}
