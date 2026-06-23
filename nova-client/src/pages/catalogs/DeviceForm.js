import React, { useEffect, useState } from "react";

import { Form, Row, Col, Input} from "antd";
import { CheckCircleOutlined} from "@ant-design/icons";
import CatalogService from "../../service/CatalogService";
import {Loading, PrimaryButton, SearchSelect,} from "../../shared/components";
import Alerts from "../../shared/alerts";

const colProps = {
  xs: { span: 24 },
  md: { span: 8 },
};
const rowProps = {
  style: { marginBottom: "1em" },
};
const validations = {
  name: [{ required: true, message: "¡El nombre es requerido!" }],
  serialNumber: [{ required: true, message: "¡El numero de serie es requerido!" }],
  inventoryNumber: [{ required: true, message: "¡El numero de inventario es requerido!" }],
  markId: [{ required: true, message: "¡La marca es requerido!" }],
  modelId: [{ required: true, message: "¡El modelo es requerido!" }],
};
async function getMarks() {
    const response = await CatalogService.getMarkAll();;
    return response.marks.map((mark) => ({ id: mark.id, description: mark.name }));
}
async function getModels(markId) {
  const response = await CatalogService.getModels(markId);
  return response.models.map((model) => ({id: model.id, description: model.name,}));
} 
export default function DeviceForm({ deviceData, onSubmit, action, spinloading }) {
  const [form] = Form.useForm();
  const [loading, setLoading] = useState(false);
  const [catalogs, setCatalogs]=useState({ marks: [], models: [] });

  async function onChangeMark(markId) {
    const models = await getModels(markId);
    form.setFieldsValue({ modelId: null });
    setCatalogs({ ...catalogs, models });
  }

  useEffect(() => { 
    async function getData() {
      setLoading(true);
      const marks = await getMarks();
      setCatalogs({ marks, models:[] });
      setLoading(false);
    }
    async function getDatass() {
      setLoading(true);
      //console.log("da:"+JSON.stringify(deviceData));
      const [marks, models] = await Promise.all([getMarks(), getModels(deviceData.markId)]);
      setCatalogs({ marks, models }); 
      setLoading(false);
    }    

    if (deviceData.name === null){
      getData();
    } else{
      getDatass();
    }
    ///getDatass();
    form.setFieldsValue({ ...deviceData });
  }, [deviceData, form]);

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
                <Form.Item label="Numero serie:" name="serialNumber" rules={validations.serialNumber}>
                  <Input placeholder="Numero de serie" style={{ width: "90%" }}  />                   
                </Form.Item>
            </Col>
            <Col {...colProps}>
                <Form.Item label="Numero inventario:" name="inventoryNumber" rules={validations.inventoryNumber}>
                  <Input placeholder="Numero inventario" style={{ width: "90%" }}  />                   
                </Form.Item>
            </Col> 
            <Col {...colProps}>
                <Form.Item label="Nombre:" name="name" rules={validations.name}>
                  <Input placeholder="Nombre" style={{ width: "90%" }}  />                   
                </Form.Item>
            </Col>                          
        </Row>
        <Row {...rowProps}>
          <Col {...colProps}>
           <Form.Item label="Marca:" name="markId" rules={validations.markId}>
            <SearchSelect dataset={catalogs.marks} onChange={onChangeMark}/> 
          </Form.Item>
          </Col>
          <Col {...colProps}>
          <Form.Item label="Modelo:" name="modelId" rules={validations.modelId}>
            <SearchSelect dataset={catalogs.models}/> 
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