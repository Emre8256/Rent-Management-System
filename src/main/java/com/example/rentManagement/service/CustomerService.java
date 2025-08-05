package com.example.rentManagement.service;

import com.example.rentManagement.dto.CustomerRequestDTO;
import com.example.rentManagement.dto.CustomerResponseDTO;
import com.example.rentManagement.entity.Customer;
import com.example.rentManagement.mapper.CustomerMapper;
import com.example.rentManagement.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public List<CustomerResponseDTO> getAllCustomers(){
        List<Customer> customers = customerRepository.findAll();
        return customerMapper.toCustomerResponseDTOList(customers);
    }

    public CustomerResponseDTO getOneCustomer(Long id){
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No Customer with id :" + id));

        return customerMapper.toCustomerResponseDTO(customer);
    }

    public List<CustomerResponseDTO> filterByNameAndSurname(String name, String surname) {
        if (surname == null) {
            List<Customer> customers = customerRepository.findByNameContainingIgnoreCase(name);
            return customerMapper.toCustomerResponseDTOList(customers);
        } else {
            List<Customer> customers = customerRepository.findByNameContainingIgnoreCaseOrSurnameContainingIgnoreCase(name, surname);
            return customerMapper.toCustomerResponseDTOList(customers);
        }
    }

    public void deleteById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No Customer with id :" + id));

        customerRepository.delete(customer);
    }

    public CustomerResponseDTO createCustomer(CustomerRequestDTO request){
        Customer newCustomer = customerMapper.toCustomer(request);
        Customer toSave = customerRepository.save(newCustomer);
        return customerMapper.toCustomerResponseDTO(toSave);
    }

    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No Customer with id :" + id));

        customerMapper.updateCustomerFromDTO(request,customer);
        Customer updated = customerRepository.save(customer);
        return customerMapper.toCustomerResponseDTO(updated);
    }
}
