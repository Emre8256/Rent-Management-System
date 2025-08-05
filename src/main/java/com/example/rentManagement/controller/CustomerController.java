package com.example.rentManagement.controller;

import com.example.rentManagement.dto.CustomerRequestDTO;
import com.example.rentManagement.dto.CustomerResponseDTO;
import com.example.rentManagement.entity.Customer;
import com.example.rentManagement.repository.CustomerRepository;
import com.example.rentManagement.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    public List<CustomerResponseDTO> getAllCustomers(){
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public CustomerResponseDTO getOneCustomer(@PathVariable Long id){
        return customerService.getOneCustomer(id);
    }

    @GetMapping("/filter")
    public List<CustomerResponseDTO> filterByNameAndSurname(@RequestParam String name, @RequestParam(required = false)String surname){
       return customerService.filterByNameAndSurname(name,surname);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        customerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<CustomerResponseDTO> createCustomer(@RequestBody CustomerRequestDTO request){
        CustomerResponseDTO newCustomer = customerService.createCustomer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCustomer);
    }

    @PatchMapping("/{id}")
    public CustomerResponseDTO updateCustomer(@PathVariable Long id ,@RequestBody CustomerRequestDTO request){
        return customerService.updateCustomer(id,request);
    }
}

