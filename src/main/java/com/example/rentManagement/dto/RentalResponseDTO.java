package com.example.rentManagement.dto;

import com.example.rentManagement.entity.Rental;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RentalResponseDTO {
    private Long id;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private CarDetailForRentals carInfos;
    private CustomerResponseDTO customerInfos;
    private Integer totalPrice ;
    private Rental.rentalStatuses rentalStatus;
}
