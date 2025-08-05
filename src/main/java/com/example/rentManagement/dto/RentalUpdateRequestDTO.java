package com.example.rentManagement.dto;

import com.example.rentManagement.entity.Rental;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RentalUpdateRequestDTO {
    private LocalDateTime endDate;
    private Integer totalPrice ;
    private Rental.rentalStatuses rentalStatus;
}
