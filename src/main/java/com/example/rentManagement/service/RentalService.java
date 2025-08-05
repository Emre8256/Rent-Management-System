package com.example.rentManagement.service;

import com.example.rentManagement.dto.RentalCreateRequestDTO;
import com.example.rentManagement.dto.RentalExtendDTO;
import com.example.rentManagement.dto.RentalResponseDTO;
import com.example.rentManagement.dto.RentalUpdateRequestDTO;
import com.example.rentManagement.entity.Car;
import com.example.rentManagement.entity.Customer;
import com.example.rentManagement.entity.Rental;
import com.example.rentManagement.mapper.RentalMapper;
import com.example.rentManagement.repository.CarRepository;
import com.example.rentManagement.repository.CustomerRepository;
import com.example.rentManagement.repository.RentalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RentalService {

    private final RentalRepository rentalRepository;
    private final CustomerRepository customerRepository;
    private final CarRepository carRepository;
    private final RentalMapper rentalMapper;

    public List<RentalResponseDTO> getAllRentals() {
        List<Rental> rentals = rentalRepository.findAll();
        return rentalMapper.toRentalResponseDTOList(rentals);
    }


    public RentalResponseDTO getOneRental(Long id) {
        Rental rental = rentalRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No rental with ID:"+id));

        return rentalMapper.toRentalResponseDTO(rental);
    }

    public List<RentalResponseDTO> getRentalsByCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No Customer with id :" + id));

        List<Rental> rentals = rentalRepository.findByCustomer(customer);
        return rentalMapper.toRentalResponseDTOList(rentals);
    }

    public List<RentalResponseDTO> getRentalsBetweenDates(LocalDate start, LocalDate end) {
        LocalDateTime startDateTime = start.atStartOfDay();
        LocalDateTime endDateTime = end.atTime(LocalTime.MAX);

        List<Rental> rentals = rentalRepository
                .findByStartDateGreaterThanEqualAndEndDateLessThanEqual(startDateTime, endDateTime);

        return rentalMapper.toRentalResponseDTOList(rentals);
    }

    public List<RentalResponseDTO> getRentalsByStatus(Rental.rentalStatuses status) {
        List<Rental> rentals = rentalRepository.findByRentalStatus(status);
        return rentalMapper.toRentalResponseDTOList(rentals);
    }

    public RentalResponseDTO createRental(RentalCreateRequestDTO request) {

        Car car = carRepository.findById(request.getCarId())
                .orElseThrow(()->new RuntimeException("No car with ID:"+request.getCarId()));

        if(car.getCarStatus()== Car.carStatuses.AVAILABLE) {
            Customer customer = customerRepository.findById(request.getCustomerId())
                    .orElseThrow(() -> new RuntimeException("No customer with ID:" + request.getCustomerId()));

            Rental newRental = new Rental();
            newRental.setStartDate(request.getStartDate());
            newRental.setEndDate(request.getEndDate());
            newRental.setCar(car);
            newRental.setCustomer(customer);

            car.setCarStatus(Car.carStatuses.RENTED);
            carRepository.save(car);

            Rental saved = rentalRepository.save(newRental);
            return rentalMapper.toRentalResponseDTO(saved);
        }
        else {
            throw new RuntimeException("The car is not available with ID"+car.getId());
        }
    }

    public RentalResponseDTO cancelRental(Long id) {
        Rental rental = rentalRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No rental with ID:"+id));

        if(rental.getRentalStatus()!= Rental.rentalStatuses.CONFIRMED) throw new RuntimeException("Cant be cancelled");
        rental.setRentalStatus(Rental.rentalStatuses.CANCELLED);
        rental.getCar().setCarStatus(Car.carStatuses.AVAILABLE);
        carRepository.save(rental.getCar());
        Rental saved =rentalRepository.save(rental);
        return rentalMapper.toRentalResponseDTO(saved);
    }

    public RentalResponseDTO finishRental(Long id) {
        Rental rental = rentalRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No rental with ID:"+id));

        if(rental.getRentalStatus()== Rental.rentalStatuses.ACTIVE || rental.getRentalStatus()== Rental.rentalStatuses.LATE){
            rental.setRentalStatus(Rental.rentalStatuses.FINISHED);
            rental.getCar().setCarStatus(Car.carStatuses.AVAILABLE);
            carRepository.save(rental.getCar());
            Rental saved =rentalRepository.save(rental);
            return rentalMapper.toRentalResponseDTO(saved);
        }else {
            throw new RuntimeException("Only ACTIVE or LATE rentals can be marked as FINISHED.");
        }
    }

    public RentalResponseDTO updateRental(Long id, RentalUpdateRequestDTO request) {
        Rental rental = rentalRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No rental with ID:"+id));

        rentalMapper.updateRentalFromDTO(request,rental);
        Rental updated = rentalRepository.save(rental);
        return rentalMapper.toRentalResponseDTO(updated);
    }

    public RentalResponseDTO extendRental(Long id, RentalExtendDTO dateRequest) {
        Rental rental = rentalRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No rental with ID:"+id));

        if(rental.getRentalStatus()== Rental.rentalStatuses.CANCELLED || rental.getRentalStatus()== Rental.rentalStatuses.FINISHED){
            throw new RuntimeException("Cant be extended");
        }
        Long addedDays = ChronoUnit.DAYS.between(rental.getEndDate(), dateRequest.getNewEndDate());
        if (addedDays <= 0) {
            throw new RuntimeException("New end date must be after current end date");
        }
        Integer addedPrice = rental.getCar().getDailyPrice() * addedDays.intValue();
        Integer oldPrice = rental.getTotalPrice();

        rental.setEndDate(dateRequest.getNewEndDate());
        rental.setTotalPrice(oldPrice+addedPrice);

        Rental saved = rentalRepository.save(rental);
        return rentalMapper.toRentalResponseDTO(saved);
    }

    @Scheduled(fixedRate = 3600000)
    public void updateLateRentals() {
        LocalDateTime now = LocalDateTime.now();
        List<Rental> activeRentals = rentalRepository.findByRentalStatus(Rental.rentalStatuses.ACTIVE);

        for (Rental rental : activeRentals) {
            if (rental.getEndDate().isBefore(now)) {
                rental.setRentalStatus(Rental.rentalStatuses.LATE);
            }
        }

        rentalRepository.saveAll(activeRentals);
        System.out.println("Late rentals updated at: " + now);
    }

    @Scheduled(fixedRate = 3600000)
    public void updateActiveRentals() {
        LocalDateTime now = LocalDateTime.now();
        List<Rental> rentals = rentalRepository.findAll();

        for (Rental rental : rentals) {
            if (rental.getRentalStatus() == Rental.rentalStatuses.CONFIRMED) {
                LocalDateTime start = rental.getStartDate();
                LocalDateTime end = rental.getEndDate();

                if ((now.isAfter(start) || now.isEqual(start)) && now.isBefore(end.plusDays(1))) {
                    rental.setRentalStatus(Rental.rentalStatuses.ACTIVE);
                    rentalRepository.save(rental);
                }
            }
        }
    }

}
