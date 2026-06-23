import { BACKEND_URL, JWT_HEADER, Messages } from "../shared/constants";
import axios from "axios";

const apicall = {
  post: async (controller, method, data) => {
    const URL = `${BACKEND_URL}/${controller}/${method}`;
    return await axios.post(URL, data, JWT_HEADER());
  },
  get: async (controller, method) => {
    const URL = `${BACKEND_URL}/${controller}/${method}`;
    return await axios.get(URL, JWT_HEADER());
  },
  handleCatch: (error) => {
    const response = { sucess: false };

    if (!error.response || error.response.status === 404) response.message = Messages.error404;
    else if (error.response.status === 500) {
      if (error.response.data.message) response.message = error.response.data.message;
    } else if (error.response.status === 400) {
      if (error.response.data.message) response.message = error.response.data.message;
    }
    return response;
  },
};

export default apicall;
