package com.maxcoolsoft.bookme.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "service_master")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceMaster {
    @Id
    @Column(name = "service_master_id", length = 15)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer serviceMasterId;

    @Column(name = "service_master_name", length = 50, nullable = false)
    private String serviceMasterName;

    @Column(name = "is_active", columnDefinition = "TINYINT default 1")
    private int isActive;
}
