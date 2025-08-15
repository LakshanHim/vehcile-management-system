package lk.vehicle.system.Vehicle_Management_System.service.Impl;

import lk.vehicle.system.Vehicle_Management_System.dto.VehicleDto;
import lk.vehicle.system.Vehicle_Management_System.entity.Vehicle;
import lk.vehicle.system.Vehicle_Management_System.repo.VehicleRepo;
import lk.vehicle.system.Vehicle_Management_System.service.VehicleService;
import lk.vehicle.system.Vehicle_Management_System.utill.VarList;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional

public class VehicleServiceImpl implements VehicleService {
    @Autowired
    ModelMapper modelMapper;
    @Autowired
    private VehicleRepo vehicleRepo;


    @Override
    public String addVehicle(VehicleDto vehicleDto) {
        if (vehicleRepo.existsById (vehicleDto.getId ())) {
            return VarList.RSP_DUPLICATED;
        } else {

            vehicleRepo.save (modelMapper.map (vehicleDto, Vehicle.class));
            return VarList.RSP_SUCCESS;
        }
    }

    @Override
    public String updateVehicle(VehicleDto vehicleDto) {
        if (vehicleRepo.existsById (vehicleDto.getId ())) {
            vehicleRepo.save (modelMapper.map (vehicleDto, Vehicle.class));
            return VarList.RSP_SUCCESS;
        } else {
            return VarList.RSP_ERROR;
        }

    }

    @Override
    public String deleteVehicle(int id) {
        if (vehicleRepo.existsById (id)) {
            vehicleRepo.deleteById (id);
            return VarList.RSP_SUCCESS;

        } else {
            return VarList.RSP_ERROR;
        }
    }

    @Override
    public List<VehicleDto> getAllVehicles() {
        List<Vehicle> all = vehicleRepo.findAll ();
        return modelMapper.map (all, new TypeToken<ArrayList<VehicleDto>> () {
        }.getType ());
    }

    @Override
    public VehicleDto getVehicleById(int id) {

        if (vehicleRepo.existsById (id)) {
            Vehicle vehicle = vehicleRepo.findById (id).orElse (null);
            return modelMapper.map (vehicle, VehicleDto.class);
        } else {
            System.out.println ("Found Not Id");
            return null;

        }

    }

}
