package lk.vehicle.system.Vehicle_Management_System.controller;

import lk.vehicle.system.Vehicle_Management_System.dto.ResponseDTO;
import lk.vehicle.system.Vehicle_Management_System.dto.VehicleDto;
import lk.vehicle.system.Vehicle_Management_System.service.VehicleService;
import lk.vehicle.system.Vehicle_Management_System.utill.VarList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/vehicle")

public class  VehicleController {
    @Autowired
    private VehicleService vehicleService;
    @Autowired
    private ResponseDTO responseDTO;

    @PostMapping("/save")

    public ResponseEntity saveVehicle(@RequestBody VehicleDto vehicleDto) {
        try {
            String res = vehicleService.addVehicle (vehicleDto);


            if (res.equals ("00")) {
                responseDTO.setCode (VarList.RSP_SUCCESS);
                responseDTO.setMessage ("Vehicle saved successfully");
                responseDTO.setContent (vehicleDto);
                return new ResponseEntity (responseDTO, HttpStatus.ACCEPTED);
            } else if (res.equals ("06")) {
                responseDTO.setCode (VarList.RSP_DUPLICATED);
                responseDTO.setMessage ("Vehicle Duplicated Saved");
                responseDTO.setContent (vehicleDto);
                return new ResponseEntity (responseDTO, HttpStatus.BAD_REQUEST);
            } else {
                responseDTO.setCode (VarList.RSP_ERROR);
                responseDTO.setMessage ("Vehicle Error");
                responseDTO.setContent (vehicleDto);
                return new ResponseEntity (responseDTO, HttpStatus.BAD_REQUEST);
            }


        } catch (Exception e) {
            e.printStackTrace ();
            responseDTO.setCode (VarList.RSP_ERROR);
            responseDTO.setMessage ("Vehicle Error");
            responseDTO.setContent (vehicleDto);
            return new ResponseEntity (responseDTO, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update")

    public ResponseEntity updateVehicle(@RequestBody VehicleDto vehicleDto) {
        try {
            String res = vehicleService.updateVehicle (vehicleDto);

            if (res.equals ("00")) {
                responseDTO.setCode (VarList.RSP_SUCCESS);
                responseDTO.setMessage ("Vehicle updated successfully");
                responseDTO.setContent (vehicleDto);
            } else if (res.equals ("01")) {
                responseDTO.setCode (VarList.RSP_ERROR);
                responseDTO.setMessage ("Vehicle Not  Updated & Check Your Data Details ");
                responseDTO.setContent (vehicleDto);
            } else {
                responseDTO.setCode (VarList.RSP_ERROR);
                responseDTO.setMessage ("Vehicle Error");
                responseDTO.setContent (null);
            }


        } catch (Exception e) {
            e.printStackTrace ();
            responseDTO.setCode (VarList.RSP_ERROR);
            responseDTO.setMessage ("Vehicle Error");
            responseDTO.setContent (null);

        }
        return new ResponseEntity (responseDTO, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @DeleteMapping("/delete/{id}")

    public ResponseEntity deleteVehicle(@PathVariable int id) {

        try {
            String res = String.valueOf (vehicleService.deleteVehicle (id));
            if (res.equals ("00")) {
                responseDTO.setCode (VarList.RSP_SUCCESS);
                responseDTO.setMessage ("Vehicle deleted successfully");
                responseDTO.setContent (id);
            } else {
                responseDTO.setCode (VarList.RSP_ERROR);
                responseDTO.setMessage ("Vehicle Error");
                responseDTO.setContent (null);

            }

        } catch (Exception e) {
            e.printStackTrace ();
            responseDTO.setCode (VarList.RSP_ERROR);
            responseDTO.setMessage ("Vehicle Error");
            responseDTO.setContent (null);
        }
        return new ResponseEntity (responseDTO, HttpStatus.INTERNAL_SERVER_ERROR);

    }

    @GetMapping("/searchId/{id}")
    public ResponseEntity searchVehicleId(@PathVariable int id) {
        try {
            VehicleDto vehicleDto = vehicleService.getVehicleById (id);
            if (vehicleDto != null) {
                responseDTO.setCode (VarList.RSP_SUCCESS);
                responseDTO.setMessage ("Vehicle Searched successfully");
                responseDTO.setContent (vehicleDto);
                return new ResponseEntity (responseDTO, HttpStatus.ACCEPTED);
            } else {
                responseDTO.setCode (VarList.RSP_ERROR);
                responseDTO.setMessage ("Vehicle Error");
                responseDTO.setContent (null);
                return new ResponseEntity (responseDTO, HttpStatus.BAD_REQUEST);

            }

        } catch (Exception e) {
            e.printStackTrace ();
            responseDTO.setCode (VarList.RSP_ERROR);
            responseDTO.setMessage ("Vehicle Error");
            responseDTO.setContent (null);

        }
        return new ResponseEntity (responseDTO, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @GetMapping("/allVehicle")
    public ResponseEntity allVehicle() {
        try {
            List<VehicleDto> allVehicles = vehicleService.getAllVehicles ();
            responseDTO.setCode (VarList.RSP_SUCCESS);
            responseDTO.setMessage ("all data search SussesFully");
            responseDTO.setContent (allVehicles);
            return new ResponseEntity (responseDTO, HttpStatus.ACCEPTED);


        } catch (Exception e) {
            e.printStackTrace ();
            responseDTO.setCode (VarList.RSP_ERROR);
            responseDTO.setMessage ("Vehicle Error");
            responseDTO.setContent (null);
        }
        return new ResponseEntity (responseDTO, HttpStatus.INTERNAL_SERVER_ERROR);

    }

}
