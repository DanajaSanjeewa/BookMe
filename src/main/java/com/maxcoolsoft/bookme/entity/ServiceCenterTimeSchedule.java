package com.maxcoolsoft.bookme.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "service_center_time_schedule")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceCenterTimeSchedule {
    @Id
    @Column(name = "service_center_time_schedule_id", length = 15)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer serviceCenterTimeScheduleId;

    // Foreign key need to add from ServiceCenterDateSchedule
    @Column(name = "service_center_time_schedule-date_Id", length = 100)
    private Integer serviceCenterTimeScheduleDateId;

    @Column(name = "service_center_time_schedule_opening_time", length = 100)
    private String serviceCenterTimeScheduleOpeningTime;

    @Column(name = "service_center_time_schedule_closing_time", length = 100)
    private String serviceCenterTimeScheduleClosingTime;

    @Column(name = "is_active", columnDefinition = "TINYINT default 1")
    private int isActive;
}
