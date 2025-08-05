package com.example.rentManagement.controller;

import com.example.rentManagement.dto.RentalCreateRequestDTO;
import com.example.rentManagement.dto.RentalExtendDTO;
import com.example.rentManagement.dto.RentalResponseDTO;
import com.example.rentManagement.dto.RentalUpdateRequestDTO;
import com.example.rentManagement.entity.Rental;
import com.example.rentManagement.service.RentalService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/rentals")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    @GetMapping
    public List<RentalResponseDTO> getAllRentals(){
        return rentalService.getAllRentals();
    }

    @GetMapping("/{id}")
    public RentalResponseDTO getOneRental(@PathVariable Long id){
        return rentalService.getOneRental(id);
    }

    @GetMapping("/customer/{id}")
    public List<RentalResponseDTO> getRentalsByCustomer(@PathVariable Long id){
        return rentalService.getRentalsByCustomer(id);
    }

    @GetMapping("/date")
    public List<RentalResponseDTO> getRentalsByDayRange(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate start,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        return rentalService.getRentalsBetweenDates(start, end);
    }

    @GetMapping("/status")
    public List<RentalResponseDTO> getRentalsByStatus(@RequestParam Rental.rentalStatuses status){
        return rentalService.getRentalsByStatus(status);
    }

    @PostMapping
    public RentalResponseDTO createRental(@RequestBody RentalCreateRequestDTO request){
        return rentalService.createRental(request);
    }

    @PatchMapping("/cancel/{id}")
    public RentalResponseDTO cancelRental(@PathVariable Long id){
        return rentalService.cancelRental(id);
    }

    @PatchMapping("/finish/{id}")
    public RentalResponseDTO finishRental(@PathVariable Long id){
        return rentalService.finishRental(id);
    }

    @PatchMapping("/{id}")
    public RentalResponseDTO updateRental(@PathVariable Long id, @RequestBody RentalUpdateRequestDTO request){
        return rentalService.updateRental(id,request);
    }

    @PatchMapping("/extend/{id}")
    public RentalResponseDTO extendRental(@PathVariable Long id, @RequestBody RentalExtendDTO dateRequest){
        return rentalService.extendRental(id,dateRequest);
    }
}
