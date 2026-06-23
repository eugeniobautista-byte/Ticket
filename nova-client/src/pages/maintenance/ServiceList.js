import React, { useState,useEffect  } from "react";
import {EyeOutlined, ExclamationCircleOutlined, DeleteOutlined, FilePdfOutlined,WarningOutlined} from "@ant-design/icons";
import alerts from "../../shared/alerts";
import { Table, Modal,message, Space, Tag} from "antd";
import { ButtonIcon,Loading} from "../../shared/components";
import Columns, { columnProps } from "../../shared/columns";
import CatalogService from "../../service/CatalogService";
import TicketService from "../../service/TicketService";
import ServiceForm from "./ServiceForm";
import { downloadBase64 } from "../../shared/functions";
import AssignForm from "./AssignForm";

const columns = (editModel,downloadPdf,assignReview)=>[
    {...columnProps,
        title: "Opcion",
            render: (row) => {
              return (
                <>
                <Space size="middle">
                    <ButtonIcon onClick={() => editModel(row.id)} 
                        tooltip={"Editar "+row.id} 
                        icon={<EyeOutlined />} 
                        color="green" /> 
                    <ButtonIcon onClick={() => downloadPdf(row.folio)}
                        size="large"
                        transparent={true}
                        tooltip="Ticket"
                        icon={<FilePdfOutlined />}
                        />
                    <ButtonIcon onClick={() => assignReview(row.id)}
                        size="large"
                        transparent={true}
                        tooltip="Asignar revisor"
                        color="red"
                        icon={<WarningOutlined />}
                        />                                                 
                </Space>             
                </>
              );
            },
    },        
    Columns.startDate,
    Columns.folio,
    Columns.serviceType,
    Columns.priority,
    Columns.operator,
    {...columnProps,
        title: "Estatus",
            render: (row) => {
              return (
                <>
                <Space size="middle">
                  <Tag color="green">{row.status}</Tag>                                          
                </Space>             
                </>
              );
            },
    },      
    //Columns.status
];

export default function ServiceList({dataset,reload}) {
  const [id, setId] = useState(null);
  const [idSer, setIdSer] = useState(null);
  const [loading, setLoading] = useState(false);
  const downloadPdf = async (folio) => {
    const key = "updatable";
    const hide = message.loading("Preparando archivo para su descarga..", 0);
    setLoading(true);
    const response = await TicketService.downloadPdf(folio);
    setLoading(false);
    hide();
    if (!response.success) return;
    message.success({ content: "Descargando archivo!", key });
    downloadBase64(response.file.fileNameWithExtension, response.file.bytes);
  };
  
  const deleteModal = async (id) => {
    const confirm = async () => {
      let table="devices";
      const response = await CatalogService.deleteId(id, table);
      setLoading(false);
      if (!response.success) return;
      message.success(response.message);
      await reload();
    };
    setLoading(true);
    Modal.confirm({
      title: "¿Estás seguro de eliminar?",
      icon: <ExclamationCircleOutlined />,
      content: "El registro se eliminara de forma permanente.",
      onOk: confirm,
      onCancel: () => setLoading(false),
      centered: true,
      zIndex: 1040,
      confirmLoading:loading
    });
  };        
    return (<>
        <Table
            rowKey="id"
            bordered
            pagination={{ position: ["bottomLeft"] }}
            style={{ marginTop: "1em",textAlign:"left",tableLayout: "auto" }}
            columns={columns(setId, downloadPdf, setIdSer)}
            scroll={{ x: columns.length * 260 }}
            dataSource={dataset}
            size="small" />
          <ModalEditForm id={id} setId={setId} reload={reload}/>  
          <ModalAssignForm id={idSer} setId={setIdSer} reload={reload}/>   
    </>);
}


function ModalEditForm({id, setId}){
  
  const [serviceData, setServiceData] = useState({});
  const [showModal, setShowModal] = useState(false);
  const [loading, setLoading] = useState(false);
  const [loadingSpiner, setLoadingSpiner] = useState(false);
  const [action, setAction]=useState(false);

  useEffect(() => {
      const getData  = async () => {
      setLoading(true);
      const response = await TicketService.getTicketData(id);
      setLoading(false);
      if (!response.success) return;
      setServiceData(response.ticketData);
      setAction(true);        
      setShowModal(true);
      };
      id === null ? setShowModal(false):getData();
    }, [id]);

    /*const getEditData = async (id) => {
    setLoading(true);
    const response = await CatalogService.getserviceData(id);
    setLoading(false);
    if (!response.success) return;
     console.log("Datos:"+id + response.deviceData);
    setServiceData(response.deviceData);
    setAction(true);
    };*/
    const editService= async (form) => {
      /*
      setLoadingSpiner(true);
      const response = await CatalogService.editService(form,id); 
      setLoadingSpiner(false);
      if (!response.success) return;
      await reload();
      alerts.success("Actualizado", "registro actualizado correctamente");
      setAction(false);
      */
    };
   //console.log("Datos:"+deviceData);
    return(
      <Modal onCancel={() => {setId(null)}} visible={showModal} width={600} zIndex={1040} centered
        title={"Informacion "+serviceData.folio} footer={null}>
          <Loading loading={loading}>
            <ServiceForm serviceData={serviceData} onSubmit={editService} action={action} spinloading={loadingSpiner}/>
          </Loading>
        </Modal>      
    );

}


function ModalAssignForm({id, setId,reload}){
  const [loading, setLoading] = useState(false);
  const [assignData, setAssignData] = useState({});
  const [loadingSpiner, setLoadingSpiner] = useState(false);
  const [showAssignModal, setShowAssignModal] = useState(false);
  const [action, setAction]=useState(false);

  useEffect(() => {
      const getData  = async () => {
      setLoading(true);
      const response = await TicketService.getUserAssign(id);
      setLoading(false);
      if (!response.success) return;
      setAssignData(response.ticketData);
      setAction(true);        
      setShowAssignModal(true);
      };
      id === null ? setShowAssignModal(false):getData();
    }, [id]); 

    const assignService = async (form) => {
      setLoadingSpiner(true);
      const response = await TicketService.assignUser(form, id); 
      setLoadingSpiner(false);
      if (!response.success) return;
      await reload();
      alerts.success("Asignado", "al personal de soporte correctamente");
      setAction(false);
  
    };  

    //console.log("DA: "+JSON.stringify(assignData));
    return(
      <Modal onCancel={() => {setId(null)}} visible={showAssignModal} width={600} zIndex={1040} centered
        title={"Folio "+assignData.folio} footer={null}>
          <Loading loading={loading}>
            <AssignForm assignData={assignData} onSubmit={assignService} action={action} spinloading={loadingSpiner}/>
          </Loading>
        </Modal>      
    );  
}