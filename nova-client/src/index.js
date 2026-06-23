import ReactDOM from "react-dom";
import { BrowserRouter} from "react-router-dom";
import App from "./app/App";
import "./index.css";
import { ConfigProvider } from "antd";
import esES from "antd/es/locale/es_ES";

ReactDOM.render(
  <BrowserRouter>
      <ConfigProvider locale={esES}>
        <App />
      </ConfigProvider>
  </BrowserRouter>,
  document.getElementById("root")
);
