import { useState, useEffect } from "react";
import { Col,Modal, Row } from "antd";
import UserService from "../../service/UserService";
import { ButtonCustom, Loading } from "../../shared/components";
import {PlusOutlined} from "@ant-design/icons";
import alerts from "../../shared/alerts";
import UserForm from "./UserForm";
import UsersData from "./UsersData";
const colProps = {
  xs: { span: 24 },
  md: { span: 8 },
};
const rowProps = {
  style: { marginBottom: "1em" },
};
export default function UserMain(props) {
    const [users, setUsers] = useState([]);
    const [loading, setLoading] = useState(true);
    const [modalFiel, setModalFiel] = useState(false);

    useEffect(() => {
        const loadCont = async () => {
          await Promise.all([loadData()]);
        };
        loadCont();
    }, []);

    const loadData = async()=>{
      setLoading(true);
      const response = await UserService.getUserAll();
      setLoading(false);
      if (!response.success) return;
      setUsers(response.users);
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
                Nuevo usuario
              </ButtonCustom>
            </Col>
            </Row>
            <Loading loading={loading}>
              <UsersData  dataset={users} reload={loadData}/>  
            </Loading>
            <ShowModalAdd modalFiel={modalFiel} setModalFiel={setModalFiel} reload={loadData}/>
        </div>
    )
}

function ShowModalAdd({props, modalFiel, setModalFiel,reload }) {
    const [userData, setUserData] = useState({username:null,name: null,email:null,areaId:0});
    const [action, setAction]=useState(false);
    const addNewUser = async (form) => {
        const response = await UserService.addNewUser(form);
        if (!response.success) return;
        await reload();
        setAction(false);
        setUserData({username:null,name: null,email:null,areaId:0})
        alerts.success("Exito!", "usuario registrado correctamente");
    };
    
    return (
        <Modal zIndex="1040" centered width="80%" title="Nuevo usuario" visible={modalFiel} footer={null}
            onCancel={() => {setModalFiel(false); setUserData({name: null})}}>
            <UserForm {...props} userData={userData} onSubmit={addNewUser} action={action}/>
        </Modal>
  );
}


