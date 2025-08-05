package com.example.rentManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RentalCreateRequestDTO {
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Long carId;
    private Long customerId;
}
