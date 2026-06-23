import React, { useEffect, useState } from "react";

import { Form, Row, Col, Input,DatePicker} from "antd";
import { CheckCircleOutlined} from "@ant-design/icons";
import CatalogService from "../../service/CatalogService";
import {Loading, PrimaryButton, SearchSelect,} from "../../shared/components";
import Alerts from "../../shared/alerts";
import { priority,process } from "../../shared/catalogs";

const colProps = {
  xs: { span: 24 },
  md: { span: 8 },
};
const colProps_d= {
  xs: { span: 24 },
  md: { span: 12 },
};
const colProps_ta = {
  xs: { span: 24 },
  md: { span: 24 },
};
const rowProps = {
  style: { marginBottom: "1em" },
};
const validations = {
  name: [{ required: true, message: "¡El nombre es requerido!" }],
  areaId: [{ required: true, message: "¡El numero de serie es requerido!" }],
  userId: [{ required: true, message: "¡El numero de inventario es requerido!" }],
  priorityId: [{ required: true, message: "¡La marca es requerido!" }],
  process: [{ required: true, message: "¡El modelo es requerido!" }],
};
async function getArea() {
    const response = await CatalogService.getArea();
    return response.areas.map((area) => ({ id: area.id, description: area.name }));
}
async function getUserArea(areaId) {
  const response = await CatalogService.getUserArea(areaId);
  return response.users.map((us) => ({id: us.id, description: us.name,}));
}
async function getServiceType() {
    const response = await CatalogService.getServiceType();
    return response.servicesType.map((se) => ({ id: se.id, description: se.name }));
}
async function getDevices() {
    const response = await CatalogService.getDevices();
    return response.devices.map((dev) => ({ id: dev.id, description: dev.name+" / "+dev.model }));
}

export default function ServiceForm({ serviceData, onSubmit, action, spinloading }) {
  const [form] = Form.useForm();
  const [loading, setLoading] = useState(false);
  const [show, setShow] =useState(false);
  const [catalogs, setCatalogs]=useState({ area: [],services:[], users:[], devices:[]});

  async function onChangeArea(areaId) {
    const users = await getUserArea(areaId);
    form.setFieldsValue({ userId: null });
    setCatalogs({ ...catalogs, users });
  }
  async function onChangeService(serviceId) {
    if (serviceId == 3){
      setShow(true);
    }else{
      setShow(false);
    }
  }
  useEffect(() => { 
    async function getData() {
      setLoading(true);
      const [area,services,devices] = await Promise.all([getArea(),getServiceType(),getDevices()]);
      setCatalogs({ area, services, devices, users:[],});
      setLoading(false);
    }
  
    async function getDatass() {
      setLoading(true);
      const [area, services, devices,users] = await Promise.all([getArea(),getServiceType(), getDevices(), getUserArea(serviceData.areaId)]);
      setCatalogs({ area, services, devices, users}); 
      setLoading(false);
    }    

    if (serviceData.serviceId === null || serviceData.serviceId === 0){
      getData();
    } else{
      getDatass();
    }
    //getData();
    form.setFieldsValue({ ...serviceData });
  }, [serviceData, form]);

  const handleFinish = async (values) => {
    await onSubmit(values);
  };

  const handleFinishFailed = () => {
    Alerts.warning("Favor de llenar correctamente", "Existen campos sin llenar.");
  };

   return (
    <Loading loading={loading}>
      <Form form={form} onFinish={handleFinish} onFinishFailed={handleFinishFailed} layout="vertical">
        <Row {...rowProps}>
          <Col {...colProps}>
            <Form.Item label="Fecha:" name="startDate" rules={validations.date}>
              <DatePicker format="DD/MM/YYYY" style={{ width: "90%" }} />
            </Form.Item>
          </Col>
          <Col {...colProps}>
                <Form.Item label="Tipo servicio:" name="serviceId" rules={validations.name}>
                  <SearchSelect dataset={catalogs.services} onChange={onChangeService}/>                  
                </Form.Item>
            </Col>
          <Col {...colProps}>
                <Form.Item label="Prioridad:" name="priorityId" rules={validations.priorityId}>
                  <SearchSelect dataset={priority}/>                  
                </Form.Item>
            </Col>           
        </Row> 
        <Row>
            <Col {...colProps}>
                <Form.Item label="Area:" name="areaId" rules={validations.areaId}>
                  <SearchSelect dataset={catalogs.area} onChange={onChangeArea}/>                   
                </Form.Item>
            </Col>
            <Col {...colProps}>
                <Form.Item label="Usuario:" name="userId" rules={validations.userId}>
                  <SearchSelect dataset={catalogs.users}/>                  
                </Form.Item>
            </Col>
            <Col {...colProps}>
                <Form.Item label="Proceso:" name="process" rules={validations.process}>
                  <SearchSelect dataset={process}/>                  
                </Form.Item>
            </Col>                       
        </Row> 
        {show && ( 
        <Row {...rowProps}>
            <Col {...colProps_d}>
                <Form.Item label="Equipo:" name="deviceId" rules={validations.name}>
                  <SearchSelect dataset={catalogs.devices} style={{ width: "97%" }} />                  
                </Form.Item>
            </Col>
            <Col {...colProps_d}>
                <Form.Item label="No Oficio:" name="oficialNumber" rules={validations.userId}>
                   <Input placeholder="Numero de oficio" style={{ width: "90%" }}/>                 
                </Form.Item>
            </Col>                        
          </Row>
          )}
        <Row {...rowProps}>
            <Col {...colProps_ta}>
                <Form.Item label="Incidente:" name="incidence" rules={validations.name}>
                  <Input placeholder="Nombre" style={{ width: "97%" }} />                  
                </Form.Item>
            </Col>
        </Row>  
        <Row {...rowProps}>
            <Col {...colProps_ta}>
                <Form.Item label="Comentario:" name="observation" rules={validations.name}>
                  <Input.TextArea placeholder="Nombre" style={{ width: "97%" }} />                  
                </Form.Item>
            </Col> 
        </Row>
        <Row {...rowProps}>
          <Col {...colProps}>
            <PrimaryButton icon={<CheckCircleOutlined />} loading={spinloading} size="large" fullWidth={false}>
             {action===true ? "Actualizar":"Guardar"}
            </PrimaryButton>
          </Col>
        </Row>
      </Form>
    </Loading>
  );
}