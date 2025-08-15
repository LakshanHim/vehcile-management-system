package lk.vehicle.system.Vehicle_Management_System.service;

import lk.vehicle.system.Vehicle_Management_System.dto.VehicleDto;

import java.util.List;

public interface VehicleService {
    String addVehicle(VehicleDto vehicleDto);

    String updateVehicle(VehicleDto vehicleDto);

    String deleteVehicle(int id);

    List<VehicleDto> getAllVehicles();

    VehicleDto getVehicleById(int id);

}
