package com.example.rentManagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Entity
@Data
@Table(name="rentals")
@NoArgsConstructor
@AllArgsConstructor
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="start_date",nullable = false)
    private LocalDateTime startDate;

    @Column(name = "end_date",nullable = false)
    private LocalDateTime endDate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="car_id")
    private Car car;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="customer_id")
    private Customer customer;

    @Column(name="total_price",nullable = false)
    private Integer totalPrice ;

    @Column(name = "rental_status",nullable = false)
    @Enumerated(EnumType.STRING)
    private rentalStatuses rentalStatus;

    @PrePersist
    public void calculatePriceBeforePersist() {
       if(this.totalPrice==null) this.totalPrice = calculatePrice();
       if(this.rentalStatus==null) this.rentalStatus=rentalStatuses.CONFIRMED;
    }

    public Integer calculatePrice() {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }
        long days = ChronoUnit.DAYS.between(startDate.toLocalDate(), endDate.toLocalDate()) + 1;
        return (int) (days * car.getDailyPrice());
    }

    public enum rentalStatuses{
        CONFIRMED,CANCELLED,ACTIVE,FINISHED,LATE
    }
}
