import alerts from "./alerts";

export const JWT_TOKEN = "accessToken";
export const BACKEND_URL = process.env.REACT_APP_API_BASE_URL || "http://localhost:8080/api";

export const Messages = {
  error404: "No se ha encontrado el recurso solicitado.",
};
export function JWT_HEADER() {
  let config = {
    headers: { Authorization: "" },
  };

  if (localStorage.getItem(JWT_TOKEN)) config.headers.Authorization = `Bearer ${localStorage.getItem(JWT_TOKEN)}`;
  return config;
}

const maxLength = 150;
const maxLengthFestival = 50;
const maxTelef= 10;
export const rulesDefault = [{ required: true }];
export const rulesFestival = [
  { required: true },
  { max: maxLengthFestival, message: `Máximo ${maxLengthFestival} caracteres` },
];
export const rulesString = [{ required: true }, { max: maxLength, message: `Máximo ${maxLength} caracteres` }];
export const email = [{ required: true}, {message: "¡El email es requerido!", type: "email" }];
export const rulesTelef=[{ required: true }, { max: maxTelef, message: `Máximo ${maxTelef} caracteres` }]
export const validateMessages = { required: "¡Este campo es requerido!" };

export const handleFinishFailed = () => {
  alerts.warning("Favor de llenar correctamente la encuesta", "Existen campos sin llenar.");
};
