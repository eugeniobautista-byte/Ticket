import UserApi from "../api/UserApi";

import Alerts from "../shared/alerts";

const UserService = {
  getUserAll: async () => {
    const response = await UserApi.getUsers();
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  addNewUser: async (form) => {
    const response = await UserApi.addNewUser(form);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  getUserData: async (curp) => {
    const response = await UserApi.getUserData(curp);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  editUserData: async (form,curp) => {
    const response = await UserApi.editUserData(form,curp);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  /*
  deleteId: async (id, table) => {
    const response = await UserApi.deleteId(id, table);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },  */  
};
export default UserService;
