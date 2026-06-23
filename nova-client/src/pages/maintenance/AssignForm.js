import React, { useEffect, useState } from "react";

import { Form, Row, Col, Input,DatePicker} from "antd";
import { CheckCircleOutlined} from "@ant-design/icons";
import CatalogService from "../../service/CatalogService";
import {Loading, PrimaryButton, SearchSelect,} from "../../shared/components";
import Alerts from "../../shared/alerts";
import { priority,process } from "../../shared/catalogs";

const colProps = {
  xs: { span: 24 },
  md: { span: 24 },
};

const rowProps = {
  style: { marginBottom: "1em" },
};
const validations = {
  areaId: [{ required: true, message: "¡El numero de serie es requerido!" }],
  userId: [{ required: true, message: "¡El numero de inventario es requerido!" }],
};
async function getUserArea(areaId) {
  const response = await CatalogService.getUserArea(areaId);
  return response.users.map((us) => ({id: us.id, description: us.name,}));
}

export default function AssignForm({ assignData, onSubmit, action, spinloading }) {
  const [form] = Form.useForm();
  const [loading, setLoading] = useState(false);
  const [catalogs, setCatalogs]=useState({users:[]});

  useEffect(() => { 
    async function getData() {
      setLoading(true);
      const [users] = await Promise.all([getUserArea(20)]);
      setCatalogs({ users});
      setLoading(false);
    }  
    getData();
    form.setFieldsValue({users:assignData.users});
  }, [assignData, form]);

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
                <Form.Item label="Usuario:" name="users">
                  <SearchSelect dataset={catalogs.users}  mode="multiple"/>                  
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