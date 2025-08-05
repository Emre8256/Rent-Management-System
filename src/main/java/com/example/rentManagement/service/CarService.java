package com.example.rentManagement.service;

import com.example.rentManagement.dto.CarRequestDTO;
import com.example.rentManagement.dto.CarResponseDTO;
import com.example.rentManagement.entity.Car;
import com.example.rentManagement.mapper.CarMapper;
import com.example.rentManagement.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;
    private final CarMapper carMapper;



    public List<CarResponseDTO> getAllCars() {
        List<Car> cars = carRepository.findAll();
        return carMapper.toCarResponseDTOList(cars);
    }

    public CarResponseDTO getOneCar(Long id){
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found with ID: " + id));

        return carMapper.toCarResponseDTO(car);
    }

    public CarResponseDTO createCar(CarRequestDTO carCreateDTO) {
        Car car = carMapper.toCar(carCreateDTO);
        Car savedCar = carRepository.save(car);
        return carMapper.toCarResponseDTO(savedCar);
    }


    public void deleteCar(Long id) {
        Car car= carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found with ID:"+id));

        carRepository.delete(car);
    }

    public CarResponseDTO updateCar(Long id, CarRequestDTO newCarData) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found with ID: " + id));

        carMapper.updateCarFromDTO(newCarData, car);

        Car updated = carRepository.save(car);

        return carMapper.toCarResponseDTO(updated);
    }

    public List<CarResponseDTO> findByStatus(Car.carStatuses status){
        List<Car> cars = carRepository.findByCarStatus(status);
        List<CarResponseDTO> carsToReturn = carMapper.toCarResponseDTOList(cars);
        return carsToReturn;
    }

    public List<CarResponseDTO> findByPriceLessThan(Integer price) {
        List<Car> cars = carRepository.findByDailyPriceLessThan(price);
        return carMapper.toCarResponseDTOList(cars);
    }
}
