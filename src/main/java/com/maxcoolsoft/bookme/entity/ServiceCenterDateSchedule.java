package com.maxcoolsoft.bookme.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "service_center_date_schedule")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceCenterDateSchedule {

    @Id
    @Column(name = "service_center_date_schedule_id", length = 15)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer serviceCenterDateScheduleId;

    @Column(name = "service_center_id", length = 15)
    private Integer serviceCenterId;

    @Column(name = "service_center_date_schedule_date", length = 15, nullable = false)
    private String serviceCenterDateScheduleDate;

    @Column(name = "is_active", columnDefinition = "TINYINT default 1")
    private int isActive;
}
