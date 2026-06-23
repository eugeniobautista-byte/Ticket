//import { HomeRoutes } from "./HomeRoutes";
import { CatalogMenus, CatalogRoutes } from "./CatalogRoutes";

const routes = [
  CatalogRoutes,
];
/*
  const getAvailableRoutes = (userProfile) => {
    const routes = [];
    if (userProfile && userProfile.userProfile != null) {
     //if (userProfile.roles === 1) {
      //routes.push(...HomeRoutes);
      routes.push(CatalogRoutes.markCatalog);
      routes.push(CatalogRoutes.servicesMain);
      routes.push(CatalogRoutes.userMain);
      //}      
    }
    return routes;
  };*/

  const getAvailableRoutes = (userProfile) => {
    const availableRoutes = []; // Rutas a retornar
    routes.forEach((routeGroup) => {
      routeGroup = Object.values(routeGroup);
      routeGroup.forEach((route) => {
        if (userProfile && userProfile.userProfile != null) {
            availableRoutes.push(route);
        }
      });
    });
    return availableRoutes;
  };
  const getAvailableMenus = (userProfile) => {
    if (!userProfile) return [];

    const menus = [];
    const menuCatalog = CatalogMenus.catalogs;
    const menuService = CatalogMenus.services;
    const menuUser = CatalogMenus.users;
    menus.push(menuCatalog);
    menus.push(menuService);
    menus.push(menuUser);
    
    return menus;
  }
  const exportedObject = {
    getAvailableRoutes,
    getAvailableMenus,
};
export default exportedObject;
