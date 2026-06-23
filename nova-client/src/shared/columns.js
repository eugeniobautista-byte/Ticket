import { stringCompare } from "./functions";

export const columnProps = { width: 200, align: "center" };

const defaultColumn = (title, name) => {
  return {
    title,
    dataIndex: name,
    sorter: (a, b) => stringCompare(a, b, name),
    ...columnProps,
  };
};

const numberColumn = (title, name) => {
  return {
    title,
    dataIndex: name,
    sorter: (a, b) => a[name] > b[name],
    ...columnProps,
  };
};
const columns = {
  nombre: defaultColumn("Nombre", "name"),
  description: defaultColumn("Estado", "description"),
  username: defaultColumn("Usuario", "username"),
  email: defaultColumn("Correo", "email"),
  area: defaultColumn("Area", "area"),
  ttmatricula: numberColumn ("Total matrícula", "totalMatricula"),
  serialNumber: defaultColumn ("No. Serie", "serialNumber"),
  inventoryNumber: defaultColumn ("No. inventario", "inventoryNumber"),
  model: defaultColumn("Marca/Modelo", "model"),

  folio:defaultColumn("Ticket", "folio"),
  startDate:defaultColumn("Fecha", "startDate"),
  serviceType:defaultColumn("Servicio", "serviceType"),
  status:defaultColumn("Estado", "status"),
  priority:defaultColumn("Prioridad", "priority"),
  operator:defaultColumn("Operador", "operator"),


};

export default columns;
