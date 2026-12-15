package com.maxcoolsoft.bookme.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "booking")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Booking {

    @Id
    @Column(name = "booking_id", length = 15)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer bookingId;

    @Column(name = "booking_date", length = 15, nullable = false)
    private String bookingDate;

    @Column(name = "barber_service_slot_id", length = 300)
    private int barberServiceSlotId;

    @Column(name = "barber_service_master_id", length = 300)
    private int barberServiceMasterId;

    @Column(name = "customer_id", length = 300)
    private int customerId;

    @Column(name = "is_active", columnDefinition = "TINYINT default 1")
    private int isActive;
}
