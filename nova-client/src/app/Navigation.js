import logo from "../images/Cecyte.png";
import {LockOutlined} from '@ant-design/icons';
import { Breadcrumb, Col, Layout,Menu } from "antd";
import { Link } from "react-router-dom";
const { Header} = Layout;

export default function Navigation({ children, logout, userProfile, availableMenus, history }) {
  return (
    <Layout>
      <Header style={{ display: 'flex', alignItems: 'center', position: 'sticky',width: '100%', }}>
      <Link className="navbar-brand" to="/" key={"logo"}>
      <div className="logo" style={{ color: 'white' }}> <img src={logo} className="img-logo-cecyte" alt="cecyte"/></div>
      </Link>
      <Menu theme="dark" mode="horizontal" defaultSelectedKeys={['1']} style={{ flex: 1, minWidth: 0}}>
        {availableMenus.map((menu) => {
          const redirect = () =>history.push(menu.path);
          return(<>
          {userProfile.userProfile && <Menu.Item key={menu.name} onClick={redirect} icon={<menu.Icon/>}>{menu.name}</Menu.Item>}
        
          </>);
          })
        }
          {userProfile.userProfile && <Menu.Item key={"Cerrar sesión"} icon={<LockOutlined/>} onClick={logout}>Salir</Menu.Item>}
        </Menu>
      </Header>
      <Breadcrumb style={{ margin: '16px 0',padding:'1em'}}></Breadcrumb>
      <Col md={{ span: 20, offset: 2 }}>
      <Layout style={{padding:'0 5px', backgroundColor: "white"}}>
              <Layout.Content style={{ minHeight: 280, padding: "2em" }}>{children}</Layout.Content>        
          </Layout>
      </Col>
    </Layout>
  );
}

