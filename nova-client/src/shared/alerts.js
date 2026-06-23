import { notification } from "antd";

const alerts = {
  success: (title, message) => {
    notification.success({
      message: title,
      description: message,
      placement: "bottomRight",
    });
  },
  info: (title, message) => {
    notification.info({
      message: title,
      description: message,
      placement: "bottomRight",
    });
  },
  error: (title, message) => {
    notification.error({
      message: title,
      description: message,
      placement: "bottomRight",
    });
  },
  warning: (title, message) => {
    notification.warning({
      message: title,
      description: message,
      placement: "bottomRight",
    });
  },
};

export default alerts;
