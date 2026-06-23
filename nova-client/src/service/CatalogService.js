import CatalogApi from "../api/CatalogApi";

import Alerts from "../shared/alerts";

const CatalogService = {
  getMarkAll: async () => {
    const response = await CatalogApi.getMarks();
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  addMark: async (form) => {
    const response = await CatalogApi.addMark(form);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  getMarkData: async (id) => {
    const response = await CatalogApi.getMarkData(id);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  editMarkData: async (id,form) => {
    const response = await CatalogApi.editMarkData(id,form);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  deleteId: async (id, table) => {
    const response = await CatalogApi.deleteId(id, table);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  //funciones para modelos
  addModel: async (form,id) => {
    const response = await CatalogApi.addModel(form,id);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  getModels: async (id) => {
    const response = await CatalogApi.getModels(id);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  getModelData: async (id) => {
    const response = await CatalogApi.getModelData(id);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  editModel: async (form,id) => {
    const response = await CatalogApi.editModel(form,id);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  }, 
  addDevice: async (form) => {
    const response = await CatalogApi.addDevice(form);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  getDevices: async () => {
    const response = await CatalogApi.getDevices();
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  getDeviceData: async (id) => {
    const response = await CatalogApi.getDeviceData(id);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  editDevice: async (form,id) => {
    const response = await CatalogApi.editDevice(form,id);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  getArea: async () => {
    const response = await CatalogApi.getAreas();
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  }, 
  getUserArea:async(areaId)=>{
    const response = await CatalogApi.getUserArea(areaId);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  }, 
  getServiceType:async()=>{
    const response = await CatalogApi.getServiceType();
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  }          
};
export default CatalogService;
