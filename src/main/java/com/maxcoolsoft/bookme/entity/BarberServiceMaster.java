package com.maxcoolsoft.bookme.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "barber_service_master")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class BarberServiceMaster {
    @Id
    @Column(name = "barber_service_master_id", length = 15)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer barberServiceMasterId;

    @Column(name = "service_center_service_id", length = 50, nullable = false)
    private int serviceCenterServiceListId;

    @Column(name = "barber_id", length = 50, nullable = false)
    private int barberId;

    @Column(name = "is_active", columnDefinition = "TINYINT default 1")
    private int isActive;
}
