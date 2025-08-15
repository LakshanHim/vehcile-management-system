package lk.vehicle.system.Vehicle_Management_System.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Data
public class ResponseDTO {
    private String code;
    private String message;
    private Object content;
}
