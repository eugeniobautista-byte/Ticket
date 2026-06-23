import React, { useState,useEffect  } from "react";
import {EyeOutlined, ExclamationCircleOutlined, DeleteOutlined} from "@ant-design/icons";
import alerts from "../../shared/alerts";
import { Table, Modal,message, Space} from "antd";
import { ButtonIcon,Loading} from "../../shared/components";
import Columns, { columnProps } from "../../shared/columns";
import CatalogService from "../../service/CatalogService";
import DeviceForm from "./DeviceForm";

const columns = (editModl,deleteModal)=>[
    {...columnProps,
        title: "Opcion",
            render: (row) => {
              return (
                <>
                <Space size="middle">
                    <ButtonIcon onClick={() => editModl(row.id)} 
                        tooltip="Editar " 
                        icon={<EyeOutlined />} 
                        color="green" /> 
                    <ButtonIcon onClick={() => deleteModal(row.id)} 
                    tooltip="Eliminar" 
                    icon={<DeleteOutlined />}
                    color="red" /> 
                </Space>             
                </>
              );
            },
    },        
    Columns.nombre,
    Columns.model,
    Columns.serialNumber,
    Columns.inventoryNumber
];

export default function DeviceList({ dataset,reload}) {
    const [id, setId] = useState(null);
    const [loading, setLoading] = useState(false);
  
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
            columns={columns(setId, deleteModal)}
            scroll={{ x: columns.length * 260 }}
            dataSource={dataset}
            size="small" />
          <ModalEditForm id={id} setId={setId} reload={reload}/>    
    </>);
}


function ModalEditForm({ id,setId,reload }){
  
  const [deviceData, setDeviceData] = useState({});
  const [showModal, setShowModal] = useState(false);
  const [loading, setLoading] = useState(false);
  const [loadingSpiner, setLoadingSpiner] = useState(false);
  const [action, setAction]=useState(false);

  useEffect(() => {
      const getData  = async () => {
      setLoading(true);
      const response = await CatalogService.getDeviceData(id);
      setLoading(false);
      if (!response.success) return;
      setDeviceData(response.deviceData);
      setAction(true);        
      setShowModal(true);
      };
      id === null ? setShowModal(false):getData();
    }, [id]);

    /*const getEditData = async (id) => {
    setLoading(true);
    const response = await CatalogService.getDeviceData(id);
    setLoading(false);
    if (!response.success) return;
     console.log("Datos:"+id + response.deviceData);
    setDeviceData(response.deviceData);
    setAction(true);
    };*/
    const editDevice= async (form) => {
      setLoadingSpiner(true);
      const response = await CatalogService.editDevice(form,id); 
      setLoadingSpiner(false);
      if (!response.success) return;
      await reload();
      alerts.success("Actualizado", "registro actualizado correctamente");
      setAction(false);
    };
   //console.log("Datos:"+deviceData);
    return(
      <Modal onCancel={() => {setId(null)}} visible={showModal} width={600} zIndex={1040} centered
        title={"Editar informacion "+deviceData.name} footer={null}>
          <Loading loading={loading}>
            <DeviceForm deviceData={deviceData} onSubmit={editDevice} action={action} spinloading={loadingSpiner}/>
          </Loading>
        </Modal>      
    );

}

