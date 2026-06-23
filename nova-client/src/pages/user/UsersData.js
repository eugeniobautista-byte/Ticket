import React, { useState,useEffect  } from "react";
import {EyeOutlined} from "@ant-design/icons";
import alerts from "../../shared/alerts";
import { Table, Modal, Space} from "antd";
import { ButtonIcon,Loading} from "../../shared/components";
import Columns, { columnProps } from "../../shared/columns";
import UserService from "../../service/UserService";
import UserForm from "./UserForm";

const columns = (editModl)=>[
    {...columnProps,
        title: "Opcion",
            render: (row) => {
              return (
                <>
                <Space size="middle">
                    <ButtonIcon onClick={() => editModl(row.username)} 
                        tooltip="Editar " 
                        icon={<EyeOutlined />} 
                        color="green" />  
                </Space>             
                </>
              );
            },
    },        
    Columns.username,
    Columns.nombre,
    //Columns.email,
    Columns.area
];

export default function UsersData({ dataset,reload}) {
    const [curp, setCurp] = useState(null);
    //const [loading, setLoading] = useState(false);
    /*
    const deleteModal = async (id) => {
      const confirm = async () => {
        let table="devices";
        const response = await UserService.deleteId(id, table);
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
      
    };    */    
    return (<>
        <Table
            rowKey="id"
            bordered
            pagination={{ position: ["bottomLeft"] }}
            style={{ marginTop: "1em",textAlign:"left",tableLayout: "auto" }}
            columns={columns(setCurp)}
            scroll={{ x: columns.length * 260 }}
            dataSource={dataset}
            size="small" />
          <ModalEditForm curp={curp} setCurp={setCurp} reload={reload}/>    
    </>);
}


function ModalEditForm({ curp,setCurp,reload }){
  
  const [userData, setUserData] = useState({});
  const [showModal, setShowModal] = useState(false);
  const [loading, setLoading] = useState(false);
  const [loadingSpiner, setLoadingSpiner] = useState(false);
  const [action, setAction]=useState(false);

  useEffect(() => {
      const getData  = async () => {
      setLoading(true);
      const response = await UserService.getUserData(curp);
      setLoading(false);
      if (!response.success) return;
      setUserData(response.userData);
      setAction(true);        
      setShowModal(true);
      };
      curp === null ? setShowModal(false):getData();
    }, [curp]);

    /*const getEditData = async (id) => {
    setLoading(true);
    const response = await UserService.getDeviceData(id);
    setLoading(false);
    if (!response.success) return;
     console.log("Datos:"+id + response.deviceData);
    setDeviceData(response.deviceData);
    setAction(true);
    };*/
    const editUser= async (form) => {
      setLoadingSpiner(true);
      const response = await UserService.editUserData(form,curp); 
      setLoadingSpiner(false);
      if (!response.success) return;
      await reload();
      alerts.success("Actualizado", "registro actualizado correctamente");
      setAction(false);
    };
   //console.log("Datos:"+deviceData);
    return(
      <Modal onCancel={() => {setCurp(null)}} visible={showModal} width="80%" zIndex={1040} centered
        title={"Editar informacion "+userData.username} footer={null}>
          <Loading loading={loading}>
            <UserForm userData={userData} onSubmit={editUser} action={action} spinloading={loadingSpiner}/>
          </Loading>
        </Modal>      
    );

}

