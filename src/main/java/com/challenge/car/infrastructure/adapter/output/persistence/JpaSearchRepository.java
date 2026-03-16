package com.challenge.car.infrastructure.adapter.output.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;

public interface JpaSearchRepository extends JpaRepository<SearchEntity, Long> {

    Optional<SearchEntity> findBySearchId(String searchId);

    @Query(value = """
    SELECT COUNT(DISTINCT s.id)
    FROM car_searches s 
    WHERE s.car_id = :carId 
    AND s.check_in = :check_in 
    AND s.check_out = :check_out 
    AND (
        SELECT ARRAY_AGG(sa.ages ORDER BY sa.list_index) 
        FROM search_ages sa 
        WHERE sa.search_id = s.id
    ) = CAST(:agesArray AS int[])
    """, nativeQuery = true)
    long countSimilarSearches(
            @Param("carId") String carId,
            @Param("check_in") LocalDate checkIn,
            @Param("check_out") LocalDate checkOut,
            @Param("agesArray") Integer[] agesArray
    );
}