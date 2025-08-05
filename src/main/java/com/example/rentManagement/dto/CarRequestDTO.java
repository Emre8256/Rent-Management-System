package com.example.rentManagement.dto;

import com.example.rentManagement.entity.Car;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarRequestDTO {

    //YOU CAN USE VALIDATION IF YOU WANT

    private String brand;
    private String model;
    private Integer year;
    private Car.fuelTypes fuelType;
    private Car.gearTypes gearType;
    private Integer seatCount;
    private String plateNumber;
    private Integer dailyPrice;
}
