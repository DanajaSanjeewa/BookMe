package com.maxcoolsoft.bookme.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.sql.Time;
import java.util.ArrayList;

@Entity
@Table(name = "barber")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Barber {

    @Id
    @Column(name = "barber_id", length = 15)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer barberId;

    @Column(name = "barber_name", length = 15, nullable = false)
    private String barberName;

    @Column(name = "barber_email", length = 100)
    private String barberEmail;

//    @Column(name = "barber_time_in")
//    private Time barberTimeIn;
//
//    @Column(name = "barber_time_out")
//    private Time barberTimeOut;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "contact_number", columnDefinition = "json")
    private ArrayList contactNumber;

    @Column(name = "barber_description", length = 300)
    private String barberDescription;

//    @Column(name = "barber_location", length = 100)
//    private String barberLocation;

//    @OneToMany(mappedBy = "barber")
//    private Set<Orders> orders;

    @Column(name = "is_active", columnDefinition = "TINYINT default 1")
    private int isActive;
}
