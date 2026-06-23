import ApiCall from "../shared/apicall";
const controller = "users";

const UserApi = {
  getUsers: async () => {
    let response = { success: true };
    const method = `users`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.users = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.users = [];
    }
    return response;
  },

  addNewUser: async (form) => {
    if (!form) form = {};
    if (!form.username) form.username=null;
    if (!form.name) form.name=null;
    if (!form.email) form.email=null;
    if (!form.areaId) form.areaId=0;
    let response = { success: true };
    
    const method = `addNewUser`;
    try {
      const apiResponse = await ApiCall.post(controller, method, form);
      response.userData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    return response;
  }, 
  getUserData: async (username) => {
    let response = { success: true };
    const method = `getUser/${username}`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.userData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.userData = [];
    }
    return response;
  },
  editUserData: async (form, username) => {
    if (!form) form = {};
    if (!form.username) form.username=null;
    if (!form.name) form.name=null;
    if (!form.email) form.email=null;
    if (!form.areaId) form.areaId=0;
    let response = { success: true };
    
    const method = `editUser/${username}`;
    try {
      const apiResponse = await ApiCall.post(controller, method, form);
      response.userData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    return response;
  },
  /*    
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
  },*/
};
export default UserApi;
