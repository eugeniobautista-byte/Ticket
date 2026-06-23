package mx.edu.cecyteo.soporte.model.device;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.cecyteo.soporte.dto.device.DeviceData;
import mx.edu.cecyteo.soporte.model.catalogs.Models;

import javax.persistence.*;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "equipo")
public class Device {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @Column(name = "nombre") private String name;
    @Column(name = "num_serie") private String serialNumber;
    @Column(name = "num_inve") private String inventoryNumber;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "modelo_id") private Models models;
    public Device(DeviceData data, Models models){
        this.name=data.getName();
        this.serialNumber= data.getSerialNumber();
        this.inventoryNumber= data.getInventoryNumber();
        this.models=models;
    }
    public void editDevice(DeviceData data, Models models){
        this.name=data.getName();
        this.serialNumber= data.getSerialNumber();
        this.inventoryNumber= data.getInventoryNumber();
        this.models=models;
    }
}
