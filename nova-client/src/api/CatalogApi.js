import ApiCall from "../shared/apicall";
const controller = "catalogs";
const controllertwo = "devices";

const CatalogApi = {
  getMarks: async () => {
    let response = { success: true };
    const method = `marks`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.marks = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.marks = [];
    }
    return response;
  },

  addMark: async (form) => {
    if (!form) form = {};
    if (!form.name) form.name=null
    let response = { success: true };
    
    const method = `addMark`;
    try {
      const apiResponse = await ApiCall.post(controller, method, form);
      response.markData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    return response;
  }, 
  getMarkData: async (id) => {
    let response = { success: true };
    const method = `getMark/${id}`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.markData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.markData = [];
    }
    return response;
  },
  editMarkData: async (id, form) => {
    if (!form) form = {};
    if (!form.name) form.name=null
    let response = { success: true };
    
    const method = `editMark/${id}`;
    try {
      const apiResponse = await ApiCall.post(controller, method, form);
      response.markData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    return response;
  },    
  deleteId: async (id, table) => {
    let response = { success: true };
    
    const method = `delete/${id}/${table}`;
    
    try {
      const apiResponse = await ApiCall.post(controller, method);
      response.message = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    console.log("datos:"+table);
    return response;
  },
  addModel: async (form,id) => {
    if (!form) form = {};
    if (!form.name) form.name=null
    let response = { success: true };
    
    const method = `addModels/${id}`;
    try {
      const apiResponse = await ApiCall.post(controller, method, form);
      response.markData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    return response;
  }, 
  getModels: async (id) => {
    if (!id) id=0;
    let response = { success: true };
    const method = `models/${id}`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.models = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.models = [];
    }
    return response;
  },
  getModelData: async (id) => {
    let response = { success: true };
    const method = `getModel/${id}`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.modelData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.modelData = [];
    }
    return response;
  },
  editModel: async (form,id) => {
    if (!form) form = {};
    if (!form.name) form.name=null
    let response = { success: true };
    
    const method = `editModel/${id}`;
    try {
      const apiResponse = await ApiCall.post(controller, method, form);
      response.modelData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    return response;
  },
  addDevice: async (form) => {
    if (!form) form = {};
    if (!form.name) form.name=null;
    if (!form.serialNumber) form.serialNumber=null;
    if (!form.inventoryNumber) form.inventoryNumber=null;
    if (!form.modelId) form.modelId=0;
    let response = { success: true };
    
    const method = `addNewDevice`;
    try {
      const apiResponse = await ApiCall.post(controllertwo, method, form);
      response.deviceData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    return response;
  }, 
  getDevices: async () => {
    //if (!id) id=0;
    let response = { success: true };
    const method = `devices`;
    try {
      const apiResponse = await ApiCall.get(controllertwo, method);
      response.devices = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.devices = [];
    }
    return response;
  }, 
  getDeviceData: async (id) => {
    let response = { success: true };
    const method = `getDevice/${id}`;
    try {
      const apiResponse = await ApiCall.get(controllertwo, method);
      response.deviceData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.deviceData = [];
    }
    return response;
  }, 
  editDevice: async (form,id) => {
    if (!form) form = {};
    if (!form.name) form.name=null;
    if (!form.serialNumber) form.serialNumber=null;
    if (!form.inventoryNumber) form.inventoryNumber=null;
    if (!form.markId) form.markId=0;
    if (!form.modelId) form.modelId=0;
    let response = { success: true };
    console.log("f:"+JSON.stringify(form));
    const method = `editDevice/${id}`;
    try {
      const apiResponse = await ApiCall.post(controllertwo, method, form);
      response.deviceData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    return response;
  }, 
  getAreas: async () => {
    let response = { success: true };
    const method = `area`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.areas = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.areas = [];
    }
    return response;
  },
  getUserArea: async (areaId) => {
    let response = { success: true };
    const method = `userArea/${areaId}`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.users = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.users = [];
    }
    return response;
  },
  getServiceType: async () => {
    let response = { success: true };
    const method = `serviceType`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.servicesType = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.servicesType = [];
    }
    return response;
  },                                           
};

export default CatalogApi;
