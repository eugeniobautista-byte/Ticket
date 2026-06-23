import React from "react";

import Icon from "@ant-design/icons";

import XmlSvg from "../icons/xml.svg";
import CloseSvg from "../icons/close.svg";
import PdfSvg from "../icons/pdf.svg";
import GroupSvg from "../icons/group.svg";

const CustomIcons = {
  PdfIcon: () => <Icon component={() => <img src={PdfSvg} alt="" />} />,
  XmlIcon: () => <Icon component={() => <img src={XmlSvg} alt="" />} />,
  CloseIcon: () => <Icon component={() => <img src={CloseSvg} alt="" />} />,
  GroupIcon: () => <Icon component={() => <img src={GroupSvg} alt="" />} />,
};

export default CustomIcons;
