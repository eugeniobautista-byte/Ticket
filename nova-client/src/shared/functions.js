import Moment from "moment";
import "moment/locale/es";

const CURPRegex1 = /^([A-Z][AEIOUX][A-Z]{2}\d{2}(?:0[1-9]|1[0-2])(?:0[1-9]|[12]\d|3[01])[HM](?:AS|B[CS]|C[CLMSH]|D[FG]|G[TR]|HG|JC|M[CNS]|N[ETL]|OC|PL|Q[TR]|S[PLR]|T[CSL]|VZ|YN|ZS)[B-DF-HJ-NP-TV-Z]{3}[A-Z\d])(\d)$/;

const CCTRegex = /^[0-9]{2}(ETC|EMS)[0-9]{4}[A-Z]$/;

export const validateCurp = (curp) => {
  if (curp) curp = curp.toUpperCase();
  return CURPRegex1.test(curp);
};
export const validateCCT = (cct) => {
  if (cct) cct = cct.toUpperCase();
  return CCTRegex.test(cct);
};
export const dateToReadableDate = (date) => {
  if (!date) return "";
  date = Moment(date);
  return Moment(date, "DD/MM/YYYY").locale("es").format("LL");
};
export const formattedDate=(date)=>{
  if (!date) return "";
  date = Moment(date);
  return Moment(date, "DD/MM/YYYY HH:mm:ss").locale("es").format("LLLL");
};
export const stringCompare = (a, b, name) => {
  if (!a[name]) a[name] = "";
  if (!b[name]) b[name] = "";
  return a[name].localeCompare(b[name]);
};
export const boolCompare = (a, b, name) => {
  return a[name].toString().localeCompare(b[name].toString());
};

export function downloadCsv(dataset, fileName) {
  const ShowLabel = true;
  var arrData = typeof dataset != "object" ? JSON.parse(dataset) : dataset;
  if (arrData.length > 0 && arrData[0].key) {
    arrData.forEach((element) => {
      delete element.key;
    });
  }
  // eslint-disable-next-line
  var CSV = "sep=," + "\r\n\n";

  var row = "";
  var index;
  if (ShowLabel) {
    for (index in arrData[0]) {
      row += index + ",";
    }

    row = row.slice(0, -1);

    CSV += row + "\r\n";
  }

  for (var i = 0; i < arrData.length; i++) {
    row = "";

    for (index in arrData[i]) {
      if (arrData[i][index] == null) arrData[i][index] = "";
      row += `"${arrData[i][index].toString().replace('"', "").replace('"', "").replace('"', "").replace('"', "")}",`;
    }

    row.slice(0, row.length - 1);

    CSV += row + "\r\n";
  }

  if (CSV === "") {
    alert("Invalid data");
    return;
  }

  var uri = "data:text/csv;charset=utf-8," + escape(CSV);

  var link = document.createElement("a");
  link.href = uri;

  link.style = "visibility:hidden";
  link.download = fileName + ".csv";

  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
}

export function getFilenameExtension(filename) {
  return filename.split(".").pop();
}

export async function fileInputToBase64(file) {
  try {
    const arrayBuffer = await new Promise((resolve, reject) => {
      const reader = new FileReader();
      reader.readAsArrayBuffer(file);
      reader.onload = () => resolve(reader.result);
      reader.onerror = (error) => reject(error);
    });
    return btoa(String.fromCharCode(...new Uint8Array(arrayBuffer)));
  } catch (error) {
    throw error;
  }
}

export function downloadBase64(fileName, base64) {
  const data = `data:application/pdf;base64,${base64}`;
  var link = document.createElement("a");
  link.href = data;

  link.style = "visibility:hidden";
  link.download = `${fileName}`;

  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
}

export function validateEmail(email) {
  const invalidDomains = ["yahoo", "gmail", "outlook", "hotmail"];
  if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) return false;
  for (let i = 0; i < invalidDomains.length; i++) {
    const domain = invalidDomains[i];
    if (email.toLowerCase().includes(domain)) {
      return false;
    }
  }
  return true;
}
export function validateEmailCualquiera(email) {
  if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) return false;
  return true;
}
