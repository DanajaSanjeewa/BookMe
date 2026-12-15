package com.maxcoolsoft.bookme.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "service_center_service_list")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceCenterServiceList {
    @Id
    @Column(name = "service_center_service_list_id", length = 15)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer serviceCenterServiceListId;

    @Column(name = "service_center_id", length = 50, nullable = false)
    private int serviceCenterId;

    @Column(name = "service_master_id", length = 50, nullable = false)
    private int serviceMasterId;

    @Column(name = "service_master_duration", length = 50, nullable = false)
    private String serviceMasterDuration;

    @Column(name = "is_active", columnDefinition = "TINYINT default 1")
    private int isActive;
}
