package mx.edu.cecyteo.soporte.dto.device;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeviceArray {
    private Integer id;
    private String name;
    private String serialNumber;
    private String inventoryNumber;
    private String model;
}
