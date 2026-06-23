package mx.edu.cecyteo.soporte.dto.device;

import lombok.Data;
import lombok.NoArgsConstructor;
import mx.edu.cecyteo.soporte.model.device.Device;

@Data
@NoArgsConstructor
public class DeviceData {
    private String name;
    private String serialNumber;
    private String inventoryNumber;
    private Integer markId;
    private Integer modelId;
    public DeviceData(Device device){
        this.name=device.getName();
        this.serialNumber= device.getSerialNumber();
        this.inventoryNumber=device.getInventoryNumber();
        this.markId=device.getModels().getMark().getId();
        this.modelId=device.getModels().getId();

    }
}
