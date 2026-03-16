package com.challenge.car.infrastructure.adapter.output.persistence;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "car_searches")
public class SearchEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String searchId;
    private String carId;
    private LocalDate checkIn;
    private LocalDate checkOut;

    @ElementCollection
    @CollectionTable(name = "search_ages", joinColumns = @JoinColumn(name = "search_id"))
    @OrderColumn(name = "list_index")
    @Column(name = "ages")
    private List<Integer> ages;

    public SearchEntity() {}

    public SearchEntity(String searchId, String carId, LocalDate checkIn, LocalDate checkOut, List<Integer> ages) {
        this.searchId = searchId;
        this.carId = carId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.ages = ages;
    }

    public String getSearchId() { return searchId; }
    public String getcarId() { return carId; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public List<Integer> getAges() { return ages; }
}