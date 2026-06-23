package mx.edu.cecyteo.soporte.controller;

import lombok.extern.log4j.Log4j;
import mx.edu.cecyteo.soporte.dto.catalogs.CatalogData;
import mx.edu.cecyteo.soporte.dto.catalogs.CatalogList;
import mx.edu.cecyteo.soporte.log.CatalogLogger;
import mx.edu.cecyteo.soporte.service.CatalogService;
import mx.edu.cecyteo.soporte.shared.AppException;
import mx.edu.cecyteo.soporte.shared.CustomResponseEntity;
import mx.edu.cecyteo.soporte.shared.LoggedUser;
import mx.edu.cecyteo.soporte.shared.UserSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@RestController
@RequestMapping("/api/catalogs")
@Log4j
public class CatalogController {
    String method="";
    @Autowired private CatalogService service;
    @GetMapping("/marks")
    public ResponseEntity<?> getMarks(@LoggedUser UserSession userSession) {
        method="getMarks";
        try {
            List<CatalogList> marks = service.getMarks();
            return CustomResponseEntity.OK(marks);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @PostMapping ("/addMark")
    public ResponseEntity<?> addMark(@LoggedUser UserSession userSession,
                                     @RequestBody CatalogData data) {
        method="addNewMarks";
        try {
            data = service.addNewMark(data);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @PostMapping ("/editMark/{id}")
    public ResponseEntity<?> editMark(@LoggedUser UserSession userSession,
                                     @RequestBody CatalogData data,
                                      @PathVariable Integer id) {
        method="editMark";
        try {
            data = service.editMark(data,id);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/getMark/{id}")
    public ResponseEntity<?> getMark(@LoggedUser UserSession userSession,
                                     @PathVariable Integer id) {
        method="getMark";
        try {
            CatalogData data = service.getMarkData(id);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }

    @PostMapping("/delete/{id}/{table}")
    public ResponseEntity<?> deleteMark(@LoggedUser UserSession userSession,
                                        @PathVariable Integer id,
                                        @PathVariable String table) {
        method="";
        String message;
        try {
            if (table.equals("models")){
                service.deleteModel(id);
                method="deleteModels";
                message="Modelo eliminado";
            }
            else if (table.equals("devices")){
                service.deleteDevice(id);
                method="deleteDevice";
                message="Equipo eliminado";
            }
            else{
                service.deleteMark(id);
                method="deleteMark";
                message="Marca eliminado";
            }
            return CustomResponseEntity.OK(message);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @PostMapping ("/addModels/{id}")
    public ResponseEntity<?> addModels(@LoggedUser UserSession userSession,
                                     @RequestBody CatalogData data,
                                       @PathVariable Integer id) {
        method="addModels";
        try {
            data = service.addNewModels(data,id);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/models/{id}")
    public ResponseEntity<?> getModels(@LoggedUser UserSession userSession,
                                       @PathVariable Integer id) {
        method="getModels";
        try {
            List<CatalogList> models = service.getModels(id);
            return CustomResponseEntity.OK(models);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/getModel/{id}")
    public ResponseEntity<?> getModelData(@LoggedUser UserSession userSession,
                                     @PathVariable Integer id) {
        method="getModelData";
        try {
            CatalogData data = service.getModelData(id);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @PostMapping ("/editModel/{id}")
    public ResponseEntity<?> editModel(@LoggedUser UserSession userSession,
                                      @RequestBody CatalogData data,
                                      @PathVariable Integer id) {
        method="editModel";
        try {
            data = service.editModel(data,id);
            return CustomResponseEntity.OK(data);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/area")
    public ResponseEntity<?> getAreas(@LoggedUser UserSession userSession) {
        method="getAreas";
        try {
            List<CatalogList> areas = service.getAreas();
            return CustomResponseEntity.OK(areas);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/serviceType")
    public ResponseEntity<?> getServiceType(@LoggedUser UserSession userSession) {
        method="getServiceType";
        try {
            List<CatalogList> servicesType = service.getServiceType();
            return CustomResponseEntity.OK(servicesType);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
    @GetMapping("/userArea/{areaId}")
    public ResponseEntity<?> getUserArea(@LoggedUser UserSession userSession,
                                          @PathVariable Integer areaId) {
        method="getUserArea";
        try {
            List<CatalogList> users = service.getUserArea(areaId);
            return CustomResponseEntity.OK(users);
        } catch (AppException exception) {
            CatalogLogger.getErrors(log, exception.getMessage(), userSession, method);
            return CustomResponseEntity.BAD_REQUEST(exception.getMessage());
        } catch (Exception exception) {
            CatalogLogger.getErrors(log, exception.toString(), userSession, method);
            return CustomResponseEntity.INTERNAL_SERVER_ERROR();
        }
    }
}
