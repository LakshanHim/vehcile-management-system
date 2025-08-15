package lk.vehicle.system.Vehicle_Management_System.repo;

import lk.vehicle.system.Vehicle_Management_System.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepo extends JpaRepository<Vehicle, Integer> {

}
