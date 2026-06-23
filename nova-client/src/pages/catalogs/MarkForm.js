import React, { useEffect, useState } from "react";

import { Form, Row, Col, Input} from "antd";
import { CheckCircleOutlined} from "@ant-design/icons";

import {Loading, PrimaryButton,} from "../../shared/components";
import Alerts from "../../shared/alerts";

const colProps = {
  xs: { span: 24 },
  md: { span: 24 },
};
const rowProps = {
  style: { marginBottom: "1em" },
};
const validations = {
  name: [{ required: true, message: "¡El nombre es requerido!" }],
};

export default function MarkForm({markData,onSubmit, action }) {
  const [form] = Form.useForm();
  const [loading, setLoading] = useState(false);
  useEffect(() => { 
    async function loadData() {
      setLoading(true);
      form.setFieldsValue({ ...markData });
      setLoading(false);
    }
    loadData();
  }, [markData,form]);

  const handleFinish = async (values) => {
    setLoading(true);
    //action == false ? await onSubmit(values):await onEdit(values)
    await onSubmit(values);
    form.setFieldsValue({ name:null});
    setLoading(false);
  };

  const handleFinishFailed = () => {
    Alerts.warning("Favor de llenar correctamente", "Existen campos sin llenar.");
  };

 

  return (
    <Loading loading={loading}>
      <Form form={form} onFinish={handleFinish} onFinishFailed={handleFinishFailed} layout="vertical">
        <Row {...rowProps}>
            <Col {...colProps}>
                <Form.Item label="Nombre:" name="name" rules={validations.name}>
                  <Input placeholder="Nombre" style={{ width: "90%" }}  />                   
                </Form.Item>
            </Col> 
        </Row>
        <Row {...rowProps}>
          <Col {...colProps}>
            <PrimaryButton icon={<CheckCircleOutlined />} loading={loading} size="large" fullWidth={false}>
             {action===true ? "Actualizar":"Guardar"}
            </PrimaryButton>
          </Col>
        </Row>
      </Form>
    </Loading>
  );
}