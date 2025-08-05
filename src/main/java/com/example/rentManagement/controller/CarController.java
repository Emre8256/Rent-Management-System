package com.example.rentManagement.controller;

import com.example.rentManagement.dto.CarRequestDTO;
import com.example.rentManagement.dto.CarResponseDTO;
import com.example.rentManagement.entity.Car;
import com.example.rentManagement.repository.CarRepository;
import com.example.rentManagement.service.CarService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
@RequiredArgsConstructor
public class CarController {


    private final CarService carService;

    @GetMapping
    public List<CarResponseDTO> getAllCars(){
        return carService.getAllCars();
    }

    @GetMapping("/{id}")
    public CarResponseDTO getOneCar(@PathVariable Long id){
        return carService.getOneCar(id);
    }

    @GetMapping("/status")
    public List<CarResponseDTO> findByStatus(@RequestParam(defaultValue = "AVAILABLE") Car.carStatuses status){
        return carService.findByStatus(status);
    }

    @GetMapping("/price")
    public List<CarResponseDTO> findByPriceLessThan(@RequestParam Integer price) {
        return carService.findByPriceLessThan(price);
    }

    @PostMapping
    public ResponseEntity<CarResponseDTO> createCar(@RequestBody CarRequestDTO carRequestDTO){
        CarResponseDTO createdCar = carService.createCar(carRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCar);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        carService.deleteCar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public CarResponseDTO update(@PathVariable Long id, @RequestBody CarRequestDTO dto) {
        return carService.updateCar(id,dto);
    }

}
