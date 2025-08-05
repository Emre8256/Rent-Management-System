package com.example.rentManagement.repository;

import com.example.rentManagement.entity.Customer;
import com.example.rentManagement.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface RentalRepository extends JpaRepository<Rental,Long> {
    List<Rental> findByCustomer(Customer customer);
    List<Rental> findByStartDateGreaterThanEqualAndEndDateLessThanEqual(LocalDateTime start, LocalDateTime end);

    List<Rental> findByRentalStatus(Rental.rentalStatuses status);
}
