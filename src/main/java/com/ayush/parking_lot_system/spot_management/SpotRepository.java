package com.ayush.parking_lot_system.spot_management;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpotRepository extends JpaRepository<Spot, Long> {

    @Query("""
            SELECT s FROM Spot s
            WHERE s.vehicle IS NULL
            LIMIT 1
            """)
    Optional<Spot> findEmptySpot();
}
