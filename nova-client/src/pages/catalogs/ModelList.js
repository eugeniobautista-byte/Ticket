import React, { useState  } from "react";
import {EyeOutlined, ExclamationCircleOutlined, DeleteOutlined} from "@ant-design/icons";
import alerts from "../../shared/alerts";
import { Table, Modal,message, Space} from "antd";
import { ButtonIcon,Loading} from "../../shared/components";
import Columns, { columnProps } from "../../shared/columns";
import CatalogService from "../../service/CatalogService";
import MarkForm from "./MarkForm";

const columns = (getEditData,deleteModal)=>[
    {...columnProps,
        title: "Opcion",
            render: (row) => {
              return (
                <>
                <Space size="middle">
                    <ButtonIcon onClick={() => getEditData(row.id)} 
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

export default function ModelList({ dataset,reload,addModel}) {
    //const [id, setId] = useState(null);
    const [loading, setLoading] = useState(false);
    const [modelData, setModelData] = useState({});
    const [action, setAction]=useState(false);
    
    const getEditData = async (id) => {
    setLoading(true);
    const response = await CatalogService.getModelData(id);
    setLoading(false);
    if (!response.success) return;
    setModelData(response.modelData);
    setAction(true);
    };

    const editModel= async (form) => {
      const response = await CatalogService.editModel(form,modelData.id); 
      if (!response.success) return;
      await reload();
      alerts.success("Actualizado", "registro actualizado correctamente");
      setAction(false);
    };
    
    const deleteModal = async (id) => {
      const confirm = async () => {
        let table="models";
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
    <Loading loading={loading}>
      <MarkForm markData={modelData} onSubmit={action === false ? addModel:editModel} action={action}></MarkForm>
    </Loading>
        
        <Table
            rowKey="id"
            bordered
            pagination={{ position: ["bottomLeft"] }}
            style={{ marginTop: "1em",textAlign:"left",tableLayout: "auto" }}
            columns={columns(getEditData,deleteModal)}
            scroll={{ x: columns.length * 260 }}
            dataSource={dataset}
            size="small" /> 
    </>);
}


