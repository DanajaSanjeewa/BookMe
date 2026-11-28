package com.maxcoolsoft.bookme.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;

@Entity
@Table(name = "service_center")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceCenter {

    @Id
    @Column(name = "service_center_id", length = 15)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer serviceCenterId;

    @Column(name = "service_center_name", length = 15, nullable = false)
    private String serviceCenterName;

    @Column(name = "service_center_email", length = 100)
    private String serviceCenterEmail;

    @Column(name = "service_center_address", length = 100)
    private String serviceCenterAddress;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "service_center_number", columnDefinition = "json")
    private ArrayList serviceCenterNumber;

    @Column(name = "service_center_location", length = 100)
    private String serviceCenterLocation;

//    @OneToMany(mappedBy = "customer")
//    private Set<Orders> orders;

    @Column(name = "is_active", columnDefinition = "TINYINT default 1")
    private int isActive;
}
