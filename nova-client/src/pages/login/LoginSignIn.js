import React, { useState } from "react";
import { Form, Input,Row, Col, Tooltip} from "antd";
import { UserOutlined, InfoCircleOutlined, LoginOutlined, LockOutlined } from '@ant-design/icons';

import { Loading, PrimaryButton } from "../../shared/components";
import LoginService from "../../service/LoginService";

const validations = {
    username: [
        {
            required: true,
            message: "¡Ingresa tu usuario!",
            /*validator: (_, value) => {
                return validateCurp(value)
                    ? Promise.resolve()
                    : Promise.reject("¡Ingresa una CURP correcta!");
            },*/
        },
    ],
    password: [
        {
            required: true,
            message: "¡Ingresa tu contraseña!",
        },
    ],
};

export default function LoginSignin(props) {
    return (
    <Row gutter={[16, 24]} justify="center">
        <Col xs={24} xl={24}>
        <LoginForm {...props} />
        </Col>
    </Row>
    );
}

function LoginForm({ history, getUserProfile }) {
    const [form] = Form.useForm();
    const [loading, setLoading] = useState(false);

    const handleLogin = async (values) => {
        setLoading(true);
        const response = await LoginService.login(values);
        if (response.success) {
            LoginService.successfulLogin(response.jwt);
            await getUserProfile();
            //setLoading(false);
            history.push("/"); 
        }
        //setLoading(false);
    };

    return (
        <Loading loading={loading}>
            <Form form={form} onFinish={handleLogin} wrapperCol={{span: 16,}}> 
                    <Col md={{ span: 16, offset: 6 }}>
                        <Form.Item name="username" rules={validations.username} >
                            <Input placeholder="Usuario" prefix={<UserOutlined className="site-form-item-icon" />}
                                suffix={
                                    <Tooltip title="No introducir espacios">
                                        <InfoCircleOutlined style={{ color: 'rgba(0,0,0,.45)' }} />
                                    </Tooltip>
                                } rules={validations.username}
                            />
                        </Form.Item>
                        <Form.Item name="password" rules={validations.password} >
                            <Input.Password prefix={<LockOutlined className="site-form-item-icon" />} placeholder="Contraseña" rules={validations.password} />
                        </Form.Item>

                        <Form.Item  wrapperCol= {{offset: 6,span: 6}}>
                        <PrimaryButton icon={<LoginOutlined />} size="medio" fullWidth={true} style={{ maxWidth: "90%" }} >
                            Iniciar sesion
                        </PrimaryButton>
                        </Form.Item>
                    </Col>
            </Form>
        </Loading>
    );
}