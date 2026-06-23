import { useState, useEffect } from "react";
import { Col,Modal, Row, Tabs } from "antd";
import CatalogService from "../../service/CatalogService";
import MarkList from "./MarkList";
import { ButtonCustom, Loading } from "../../shared/components";
import {PlusOutlined} from "@ant-design/icons";
import alerts from "../../shared/alerts";
import MarkForm from "./MarkForm";
import DeviceForm from "./DeviceForm";
import DeviceList from "./DeviceList";
const colProps = {
  xs: { span: 24 },
  md: { span: 8 },
};
const rowProps = {
  style: { marginBottom: "1em" },
};
export default function CatalogTab(props) {
    const [marks, setMarks] = useState([]);
    const [loading, setLoading] = useState(true);
    const [modalFiel, setModalFiel] = useState(false);
    const [modalFielDevice, setModalFielDevice] = useState(false);

    const [devices, setDevices] = useState([]);
    useEffect(() => {
        const loadCont = async () => {
          await Promise.all([loadData(), loadDevices()]);
        };
        loadCont();
    }, []);

    const loadData = async()=>{
      setLoading(true);
      const response = await CatalogService.getMarkAll();
      setLoading(false);
      if (!response.success) return;
      setMarks(response.marks);
    }    
    const loadDevices = async()=>{
      setLoading(true);
      const response = await CatalogService.getDevices();
      setLoading(false);
      if (!response.success) return;
      setDevices(response.devices);
    }

    const toggleModalFiel = () => {
        setModalFiel(!modalFiel);
    };
    const toggleModalFiel2 = () => {
        setModalFielDevice(!modalFielDevice);
    };
    return (
    <Tabs defaultActiveKey="1" type="card">
        <Tabs.TabPane tab="Marcas/Modelos" key="1">
            <Row {...rowProps}>
            <Col  {...colProps}></Col><Col {...colProps}></Col>
            <Col {...colProps}>
              <ButtonCustom tooltip="Agregar" color="gold" fullWidth onClick={toggleModalFiel} loading={loading} icon={<PlusOutlined />}>
                Agregar
              </ButtonCustom>
            </Col>
            </Row>
            <Loading loading={loading}>  
            <MarkList dataset={marks} reload={loadData}/>
            </Loading>
            <ShowModalAdd modalFiel={modalFiel} setModalFiel={setModalFiel} reload={loadData}/>
        </Tabs.TabPane>
        <Tabs.TabPane tab="Equipos" key="2">
            <Col  {...colProps}></Col><Col {...colProps}></Col>
            <Col {...colProps}>
              <ButtonCustom tooltip="Agregar" color="gold" fullWidth onClick={toggleModalFiel2} loading={loading} icon={<PlusOutlined />}>
                Agregar equipo
              </ButtonCustom>
            </Col>
            <Loading loading={loading}>  
              <DeviceList dataset={devices} reload={loadDevices}/>
            </Loading>            
            <ShowModalAddDevices modalFiel={modalFielDevice} setModalFiel={setModalFielDevice} reload={loadDevices}/>         
        </Tabs.TabPane>
    </Tabs>
    
    )
}


function ShowModalAdd({props, modalFiel, setModalFiel,reload }) {
  const [markData, setMarkData] = useState({});
  const [action, setAction]=useState(false);
  const addMark = async (form) => {
    const response = await CatalogService.addMark(form);
    if (!response.success) return;
    await reload();
    setAction(false);
    alerts.success("Exito!", "marca registrado correctamente");
  };

  return (
    <Modal
      zIndex="1040"
      centered width={300}
      title="Agregar Marca"
      visible={modalFiel}
      footer={null}
      onCancel={() => {
        setModalFiel(false);
        setMarkData({
          name: null
        })
      }}>
      <MarkForm {...props} markData={markData} onSubmit={addMark} action={action}/>
    </Modal>
  );
}


function ShowModalAddDevices({modalFiel, setModalFiel,reload}) {
  const [deviceData, setDeviceData] = useState({name: null,serialNumber:null,inventoryNumber:null, markId:0, modelId:0});
  const [action, setAction]=useState(false);
  const [loadingSpiner, setLoadingSpiner] = useState(false);
  const addDevices = async (form) => {
    setLoadingSpiner(true);
    const response = await CatalogService.addDevice(form);
    setLoadingSpiner(false);
    if (!response.success) return;
    await reload();
    setAction(false);
    alerts.success("Exito!", "marca registrado correctamente");
    setDeviceData({name: null,serialNumber:null,inventoryNumber:null, markId:0,modelId:0});
  };

  return (
    <Modal
      zIndex="1040"
      centered width="70%"
      title="Agregar Equipos"
      visible={modalFiel}
      footer={null}
      onCancel={() => {
        setModalFiel(false);
        setDeviceData({
          name: null,
          serialNumber:null,
          inventoryNumber:null,
          markId:0,
          modelId:0
        })
      }}>
      <DeviceForm deviceData={deviceData} onSubmit={addDevices} action={action} spinloading={loadingSpiner}/>
    </Modal>
  );
}