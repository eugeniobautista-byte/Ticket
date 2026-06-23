import React from "react";
import { LockOutlined } from "@ant-design/icons";
import { Button} from "antd";

export default function ButtonLogout ({logout}) {
  return (
    <><Button 
    type="link"
    icon={<LockOutlined />}
    size="middle"
    onClick={logout}
    style={{ color: "white" }}
    >Cerrar Sesión</Button>             
    </>

        
  );
}
