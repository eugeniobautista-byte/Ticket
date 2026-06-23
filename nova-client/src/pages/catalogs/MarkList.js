import React, { useEffect, useState  } from "react";
import {EyeOutlined, ExclamationCircleOutlined,DeleteOutlined} from "@ant-design/icons";
import alerts from "../../shared/alerts";
import { Tabs,Table, Modal,message, Space} from "antd";
import { ButtonIcon,Loading} from "../../shared/components";
import Columns, { columnProps } from "../../shared/columns";
import CatalogService from "../../service/CatalogService";
import MarkForm from "./MarkForm";
import ModelList from "./ModelList";

const columns = (toggleModal,deleteModal)=>[
    {...columnProps,
        title: "Opcion",
            render: (row) => {
              return (
                <>
                <Space size="middle">
                    <ButtonIcon onClick={() => toggleModal(row.id)} 
                        tooltip="Editar" 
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
];

export default function MarkList({ dataset,reload}) {
    const [id, setId] = useState(null);
    const [loading, setLoading] = useState(true);
    const deleteModal = async (id) => {
      const confirm = async () => {
        const response = await CatalogService.deleteId(id);
        setLoading(false);
        if (!response.success) return;
        message.success(response.message);
        await reload();
      };
      //setLoading(true);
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
            columns={columns(setId,deleteModal)}
            scroll={{ x: columns.length * 260 }}
            dataSource={dataset}
            size="small" />
            <ModalForm id={id} setId={setId} reload={reload}/>  
    </>);
}

function ModalForm({id,setId,reload}){
    const [loading, setLoading] = useState(true);
    const [showModal, setShowModal] = useState(false);
    const [markData, setMarkData]=useState([]);
    const [action, setAction]=useState(false);
    const [modelList,setModelList]=useState([]);

    useEffect(() => {
      const getData  = async () => {
      setLoading(true);
      const response = await CatalogService.getMarkData(id);
      const response2 = await CatalogService.getModels(id);
      setLoading(false); 
      if (!response.success) return; 
      setMarkData(response.markData);
      setModelList(response2.models);
      setAction(true);            
      setShowModal(true);
      };
      if(id === null){
        setMarkData([]);
        setModelList([]);
        setShowModal(false);
      }else{
        getData();
      }
      //id === null ? setShowModal(false):getData();
    }, [id]);

    const loadModels = async() => {
      setLoading(true);
      const response = await CatalogService.getModels(id);
      setLoading(false);
      if (!response.success) return;
      setModelList(response.models);
    }   
    const editMark= async (form) => {
      const response = await CatalogService.editMarkData(id, form); 
      if (!response.success) return;
      await reload();
      alerts.success("Actualizado", "registro actualizado correctamente");
      setAction(true);
    };

    const addModel = async (form) => {
    const response = await CatalogService.addModel(form,id);
    if (!response.success) return;
    await loadModels();
    alerts.success("Exito!", "modelo registrado correctamente");
  };        

    return(
    <Modal onCancel={() => {setId(null)}} visible={showModal} width={600} zIndex={1040} centered
        title={"Editar informacion"} footer={null}>
        <Tabs defaultActiveKey="1" type="card">
          <Tabs.TabPane tab="Marca" key="1">
            <Loading loading={loading}>
              <MarkForm markData={markData} onSubmit={editMark} action={action}/>
            </Loading>
          </Tabs.TabPane>
          <Tabs.TabPane tab="Modelos" key="2">
            <Loading loading={loading}>
            <ModelList dataset={modelList} reload={loadModels} addModel={addModel}/>
            </Loading>
          </Tabs.TabPane>
        </Tabs>             
    </Modal>        
    );    
  }

