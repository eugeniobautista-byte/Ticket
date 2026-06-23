import ApiCall from "../shared/apicall";
import Moment from "moment";
const controller = "ticket";

const TicketApi = {
  addNewTicket: async (form) => {
    if (!form) form = {};
    if (!form.startDate) form.startDate=null;
    if (!form.officialNumber) form.officialNumber=null;
    if (!form.incidence) form.incidence=null;
    if (!form.observation) form.observation=null;
    if (!form.process) form.process=null;
    if (!form.priorityId) form.priorityId=0;
    if (!form.userId) form.userId=0;
    if (!form.serviceId) form.serviceId=0;
    let response = { success: true };
    
    const method = `addNewTicket`;
    try {
      const apiResponse = await ApiCall.post(controller, method, form);
      response.ticketData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    return response;
  },
  getTicketData: async(id) => {
    if (!id) id=0;
    let response = { success: true };
    const method = `getTicket/${id}`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.ticketData = apiResponse.data;
      response.ticketData.startDate = Moment(
        response.ticketData.startDate,
        "YYYY/MM/DD"
      );      
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.ticketData = [];
    }
    return response;
  },
  getTickets: async () => {
    //if (!id) id=0;
    let response = { success: true };
    const method = `tickets`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.tickets = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.tickets = [];
    }
    return response;
  },
  downloadPdf: async (folio) => {
    if (!folio) folio = "";
    let response = { success: true };

    const method = `downloadPdf/${folio}`;

    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.file = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.file = {};
    }
    return response;
  },
  assignUser: async (form,id) => {
    if (!form) form = {};
    let response = { success: true };
    console.log("Datos:"+JSON.stringify(form));
    const method = `assignUsers/${id}`;
    try {
      const apiResponse = await ApiCall.post(controller, method, form);
      response.assignData = apiResponse.data;
    } catch (error) {
      response = ApiCall.handleCatch(error);
    }
    return response;
  },

  getUserAssign: async(id) => {
    if (!id) id=0;
    let response = { success: true };
    const method = `getUserAssign/${id}`;
    try {
      const apiResponse = await ApiCall.get(controller, method);
      response.ticketData = apiResponse.data;
      //response.ticketData.users=response.ticketData.users.map((us) => ({id: us.userId, description: us.name,}))    
    } catch (error) {
      response = ApiCall.handleCatch(error);
      response.ticketData = [];
    }
    return response;
  },             
};
export default TicketApi;