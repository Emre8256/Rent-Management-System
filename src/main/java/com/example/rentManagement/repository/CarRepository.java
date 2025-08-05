package com.example.rentManagement.repository;

import com.example.rentManagement.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car,Long> {

    List<Car> findByCarStatus(Car.carStatuses status);
    List<Car> findByDailyPriceLessThan(Integer maxPrice);
}
