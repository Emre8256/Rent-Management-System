package com.example.rentManagement.dto;

import com.example.rentManagement.entity.Car;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarResponseDTO {
    private Long id;          //EXTRA ID
    private String brand;
    private String model;
    private Integer year;
    private Car.fuelTypes fuelType;
    private Car.gearTypes gearType;
    private Integer seatCount;
    private String plateNumber;
    private Integer dailyPrice;
    private Car.carStatuses carStatus ;
}
