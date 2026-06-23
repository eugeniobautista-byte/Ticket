import TicketApi from "../api/TicketApi";

import Alerts from "../shared/alerts";

const TicketService = {
  addNewTicket: async (form) => {
    const response = await TicketApi.addNewTicket(form);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  getTicketData: async (id) => {
    const response = await TicketApi.getTicketData(id);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  getTickets: async () => {
    const response = await TicketApi.getTickets();
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  downloadPdf: async (folio) => {
    const response = await TicketApi.downloadPdf(folio);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  assignUser: async (form,id) => {
    const response = await TicketApi.assignUser(form,id);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },
  getUserAssign: async (id) => {
    const response = await TicketApi.getUserAssign(id);
    if (!response.success) Alerts.error("Ha ocurrido un error", response.message);
    return response;
  },      
}
export default TicketService;