package com.ayush.parking_lot_system.spot_management;

import com.ayush.parking_lot_system.parking.Vehicle;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "spots")
@NoArgsConstructor
@Getter
@Setter
public class Spot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @OneToOne
    private Vehicle vehicle;
}
