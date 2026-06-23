import { useState, useEffect } from "react";
import { Col,Modal, Row } from "antd";
import CatalogService from "../../service/CatalogService";
import { ButtonCustom, Loading } from "../../shared/components";
import {PlusOutlined} from "@ant-design/icons";
import alerts from "../../shared/alerts";
import ServiceForm from "./ServiceForm";
import TicketService from "../../service/TicketService";
import ServiceList from "./ServiceList";
import { formattedDate, dateToReadableDate  } from "../../shared/functions";
const colProps = {
  xs: { span: 24 },
  md: { span: 8 },
};
const rowProps = {
  style: { marginBottom: "1em" },
};
export default function ServiceMain(props) {
    const [tickets, setTickets] = useState([]);
    const [loading, setLoading] = useState(true);
    const [modalFiel, setModalFiel] = useState(false);
    ///const [modalFielDevice, setModalFielDevice] = useState(false);

    useEffect(() => {
        const loadCont = async () => {
          await Promise.all([loadData()]);
        };
        loadCont();
    }, []);

    const loadData = async()=>{
      setLoading(true);
      const response = await TicketService.getTickets();
      const da = response.tickets.map((d) => ({
        id:d.id,
        startDate:dateToReadableDate(d.startDate),
        folio:d.folio,
        serviceType:d.serviceType,
        priority:d.priority==1 ? "Alta":d.priority==2 ? "Media":"Baja",
        operator:d.operator,
        status:d.status==1 ? "Pendiente":d.status==2 ? "En proceso":"Terminado",
      }));
      setLoading(false);
      if (!response.success) return;
      setTickets(da);
    }    
    const toggleModalFiel = () => {
        setModalFiel(!modalFiel);
    };
    return (
        <div>
            <Row {...rowProps}>
            <Col  {...colProps}></Col><Col {...colProps}></Col>
            <Col {...colProps}>
              <ButtonCustom tooltip="Agregar" color="gold" fullWidth onClick={toggleModalFiel} loading={loading} icon={<PlusOutlined />}>
                Nuevo ticket
              </ButtonCustom>
            </Col>
            </Row>
            <Loading loading={loading}>
              <ServiceList dataset={tickets} reload={loadData}/>  
            </Loading>
            <ShowModalAdd modalFiel={modalFiel} setModalFiel={setModalFiel} reload={loadData}/>
        </div>
    )
}

function ShowModalAdd({props, modalFiel, setModalFiel,reload }) {
    const [serviceData, setServiceData] = useState({startDate: null,officialNumber:null,incidence:null,
      observation:null,process:0,priorityId:0
      ,areaId:0,userId:0, serviceId:0});
    const [action, setAction]=useState(false);
    
    const addNewService = async (form) => {
        const response = await TicketService.addNewTicket(form);
        if (!response.success) return;
        await reload();
        setServiceData({startDate: null,officialNumber:null,incidence:null,observation:null,process:0,priorityId:0 ,areaId:0,userId:0, serviceId:0});   
        setAction(false);
        alerts.success("Exito!", "Ticket registrado correctamente");
    };
    
    return (
        <Modal zIndex="1040" centered width="80%" title="Nuevo ticket" visible={modalFiel} footer={null}
            onCancel={() => {setModalFiel(false); 
              setServiceData({startDate: null,officialNumber:null,incidence:null,observation:null,
                process:0,priorityId:0 ,areaId:0,userId:0, serviceId:0})}}>
            <ServiceForm {...props} serviceData={serviceData} onSubmit={addNewService} action={action}/>
        </Modal>
  );
}


