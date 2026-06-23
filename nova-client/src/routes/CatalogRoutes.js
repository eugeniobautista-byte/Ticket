//import { Component } from 'react';
import CatalogTab from '../pages/catalogs/CatalogTab';
import ServiceMain from '../pages/maintenance/ServiceMain';
import UserMain from '../pages/user/UserMain';
import {ContainerOutlined,ToolOutlined, UserOutlined} from '@ant-design/icons';
export const CatalogRoutes = {
  markCatalog: {
    path: "/Catalogos",
    Component: CatalogTab,
  },
  servicesMain:{
    path:"/Servicios",
    Component: ServiceMain
  },
  userMain:{
    path:"/Usuarios",
    Component: UserMain
  }

};
export const CatalogSubmenus = {

}
export const CatalogMenus = {
  catalogs: {
    path: "/Catalogos",
    name: "Catalogos",
    Icon: ContainerOutlined,
  },
  services:{
    path: "/Servicios",
    name: "Servicios",
    Icon:ToolOutlined,
  },
  users:{
    path:"/Usuarios",
    name:"Usuarios",
    Icon:UserOutlined
  }
};
