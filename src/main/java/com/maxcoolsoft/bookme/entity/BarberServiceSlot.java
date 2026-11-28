package com.maxcoolsoft.bookme.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.sql.Time;
import java.util.ArrayList;

@Entity
@Table(name = "barber_service_slot")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class BarberServiceSlot {
    @Id
    @Column(name = "barber_service_slot_id", length = 15)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer barberServiceSlotId;

    @Column(name = "barber_service_slot_description", length = 300)
    private String barberServiceSlotDescription;

    @Column(name = "service_center_time_schedule_id", length = 300)
    private String serviceCenterTimeScheduleId;

    @Column(name = "barber_id", length = 300)
    private String barberId;

//    @Column(name = "barber_location", length = 100)
//    private String barberLocation;

    @Column(name = "is_active", columnDefinition = "TINYINT default 1")
    private int isActive;
}
