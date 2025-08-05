package com.example.rentManagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.repository.cdi.Eager;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name="cars")
@NoArgsConstructor
@AllArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="brand",nullable = false)
    private String brand;

    @Column(name="model",nullable = false)
    private String model;

    @Enumerated(EnumType.STRING)
    @Column(name="fuel_type")
    private fuelTypes fuelType;

    @Enumerated(EnumType.STRING)
    @Column(name="gear_type")
    private gearTypes gearType;

    @Column(name="seat_count")
    private Integer seatCount;

    @Column(name="year",nullable = false)
    private Integer year;

    @Enumerated(EnumType.STRING)
    @Column(name="car_status",nullable = false )
    private carStatuses carStatus ;

    @Column(name="plate_number",nullable = false, unique = true)
    private String plateNumber;

    @Column(name="daily_price",nullable = false)
    private Integer dailyPrice;

    @OneToMany(mappedBy = "car")
    private List<Rental> rentals = new ArrayList<>();

    public enum carStatuses{
        AVAILABLE,RENTED,MAINTENANCE
    }

    public enum gearTypes{
        AUTOMATIC,MANUEL
    }

    public enum fuelTypes{
        GASOLINE,DIESEL,ELECTRIC,HYBRID,LPG
    }

    @PrePersist
    public void prePersist(){
        if(this.carStatus==null) this.carStatus=carStatuses.AVAILABLE;
    }
}
