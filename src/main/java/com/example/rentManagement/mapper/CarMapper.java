package com.example.rentManagement.mapper;

import com.example.rentManagement.dto.CarDetailForRentals;
import com.example.rentManagement.dto.CarRequestDTO;
import com.example.rentManagement.dto.CarResponseDTO;
import com.example.rentManagement.entity.Car;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CarMapper {

    // ENTITY TO CUSTOM DTO
    CarDetailForRentals toCarDetailForRentals(Car car);
    List<CarDetailForRentals> toCarDetailForRentalsList(List<Car> cars);

    // ENTITY TO RESPONSE DTO
    CarResponseDTO toCarResponseDTO(Car car);
    List<CarResponseDTO> toCarResponseDTOList(List<Car> cars);

    // REQUEST DTO TO ENTITY
    Car toCar(CarRequestDTO dto);
    List<Car> toCarList(List<CarRequestDTO> dtos);

    //For patch mapping
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateCarFromDTO(CarRequestDTO dto, @MappingTarget Car entity);
}

