package com.example.rentManagement.repository;

import com.example.rentManagement.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
    List<Customer> findByNameContainingIgnoreCaseOrSurnameContainingIgnoreCase(String name, String surname);

    List<Customer> findByNameContainingIgnoreCase(String name);
}
