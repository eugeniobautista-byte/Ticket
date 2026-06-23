package mx.edu.cecyteo.soporte.controller;

import lombok.extern.log4j.Log4j;
import mx.edu.cecyteo.soporte.dto.catalogs.CatalogData;
import mx.edu.cecyteo.soporte.dto.catalogs.CatalogList;
import mx.edu.cecyteo.soporte.dto.device.DeviceArray;
import mx.edu.cecyteo.soporte.dto.device.DeviceData;
import mx.edu.cecyteo.soporte.log.CatalogLogger;
import mx.edu.cecyteo.soporte.service.DeviceService;
import mx.edu.cecyteo.soporte.shared.AppException;
import mx.edu.cecyteo.soporte.shared.CustomResponseEntity;
import mx.edu.cecyteo.soporte.shared.LoggedUser;
import mx.edu.cecyteo.soporte.shared.UserSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
@Log4j
public class DeviceController {
    String method="";
    @Autowired private DeviceService service;
    @PostMapping("/addNewDevice")
    public ResponseEntity<?> addDevice(@LoggedUser UserSession userSession,
                                       @RequestBody DeviceData data) {
        method="addNewDevice";
        try {
            //System.out.println("Datos:"+data);
            data = service.addNewDevice(data);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/devices")
    public ResponseEntity<?> getDevices(@LoggedUser UserSession userSession) {
        method="getDevice";
        try {
            List<DeviceArray> devices = service.getAllDevice();
            return CustomResponseEntity.OK(devices);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/getDevice/{id}")
    public ResponseEntity<?> getDeviceData(@LoggedUser UserSession userSession,
                                          @PathVariable Integer id) {
        method="getDeviceData";
        try {
            DeviceData data = service.getDeviceData(id);
            //System.out.println(data);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @PostMapping("/editDevice/{id}")
    public ResponseEntity<?> editDevice(@LoggedUser UserSession userSession,
                                       @RequestBody DeviceData data,
                                       @PathVariable Integer id) {
        method="editDevice";
        try {
            //System.out.println(data);
            data = service.editDevice(data,id);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
}
