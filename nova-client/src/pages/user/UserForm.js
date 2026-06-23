import React, { useEffect, useState } from "react";

import { Form, Row, Col, Input} from "antd";
import { CheckCircleOutlined} from "@ant-design/icons";
import CatalogService from "../../service/CatalogService";
import {Loading, PrimaryButton, SearchSelect,} from "../../shared/components";
import { validateCurp, validateEmail,} from "../../shared/functions";
import Alerts from "../../shared/alerts";

const colProps = {
  xs: { span: 24 },
  md: { span: 8 },
};
const rowProps = {
  style: { marginBottom: "1em" },
};
const validations = {
    username: [{
      required: true,
      validator: (_, value) => {
        if(validateCurp(value)){
          return Promise.resolve();
        } else {
          return Promise.reject("¡Ingresa una CURP correcta!");
        } 
      },
    }],
    name: [{ required: true, message: "¡El nombre es requerido!" }],
    email: [{ 
        required: true, 
        validator: (_, value) => {  
        if(validateEmail(value)){
          return Promise.resolve()
        }else {
          return Promise.reject("¡Ingresa un Correo Correcto!");
        }
      }, 
    }],     
    areaId: [{ required: true, message: "¡Area requerido" }],
    statusId: [{ required: true, message: "¡El estatus es requerido!" }],
};
async function getArea() {
    const response = await CatalogService.getArea();;
    return response.areas.map((area) => ({ id: area.id, description: area.name }));
}
export default function UserForm({ userData, onSubmit, action, spinloading }) {
  const [form] = Form.useForm();
  const [loading, setLoading] = useState(false);
  const [catalogs, setCatalogs]=useState({ area: []});

  useEffect(() => { 
    async function getData() {
      setLoading(true);
      const area = await getArea();
      setCatalogs({ area});
      form.setFieldsValue({ ...userData });
      setLoading(false);
    }
    getData();

    
  }, [userData, form]);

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
                <Form.Item label="CURP:" name="username" rules={validations.curp}>
                  <Input placeholder="Numero de serie" style={{ width: "90%" }}  />                   
                </Form.Item>
            </Col>
            <Col {...colProps}>
                <Form.Item label="Nombre Completo:" name="name" rules={validations.name}>
                  <Input placeholder="Numero inventario" style={{ width: "90%" }}  />                   
                </Form.Item>
            </Col> 
            <Col {...colProps}>
                <Form.Item label="Correo:" name="email" rules={validations.email}>
                  <Input placeholder="Nombre" style={{ width: "90%" }}  />                   
                </Form.Item>
            </Col>                          
        </Row>
        <Row {...rowProps}>
          <Col {...colProps}>
           <Form.Item label="Area:" name="areaId" rules={validations.areaId}>
            <SearchSelect dataset={catalogs.area} /> 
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