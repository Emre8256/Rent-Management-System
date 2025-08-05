package com.example.rentManagement.mapper;

import com.example.rentManagement.dto.RentalResponseDTO;
import com.example.rentManagement.dto.RentalUpdateRequestDTO;
import com.example.rentManagement.entity.Rental;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CarMapper.class, CustomerMapper.class})
public interface RentalMapper {

    @Mapping(source = "car", target = "carInfos")
    @Mapping(source = "customer", target = "customerInfos")
    RentalResponseDTO toRentalResponseDTO(Rental rental);

    List<RentalResponseDTO> toRentalResponseDTOList(List<Rental> rentals);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateRentalFromDTO(RentalUpdateRequestDTO dto, @MappingTarget Rental entity);
}

