import { Title } from "../../shared/components";
import { Breadcrumb} from "antd";
export default function MainStart() {
  return (
    <> 
    <Breadcrumb style={{ margin: '16px 0',padding:'1em'}}>
    </Breadcrumb>
    <div>
      <Title>Bienvenido</Title>
      <p>Aplicación web dedicada para soporte y mantenimiento del CECYTEO</p>
    </div>
    </>
  );
}