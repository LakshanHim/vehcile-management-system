package lk.vehicle.system.Vehicle_Management_System.dto;

import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class VehicleDto {
    private int id;
    private String brand;
    private String model;
    private String color;
    private double price;


}
