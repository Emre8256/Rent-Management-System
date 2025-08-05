package com.example.rentManagement.mapper;

import com.example.rentManagement.dto.CarRequestDTO;
import com.example.rentManagement.dto.CustomerRequestDTO;
import com.example.rentManagement.dto.CustomerResponseDTO;
import com.example.rentManagement.entity.Car;
import com.example.rentManagement.entity.Customer;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerResponseDTO toCustomerResponseDTO(Customer customer);

    List<CustomerResponseDTO> toCustomerResponseDTOList(List<Customer> customers);

    Customer toCustomer(CustomerRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateCustomerFromDTO(CustomerRequestDTO dto, @MappingTarget Customer entity);
}
