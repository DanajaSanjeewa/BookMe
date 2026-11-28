package com.maxcoolsoft.bookme.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;

@Entity
@Table(name = "customer")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Customer {

    @Id
    @Column(name = "customer_id", length = 15)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer customerId;

    @Column(name = "customer_name", length = 15, nullable = false)
    private String customerName;

    @Column(name = "customer_email", length = 100)
    private String customerEmail;

    @Column(name = "customer_address", length = 100)
    private String customerAddress;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "contact_number", columnDefinition = "json")
    private ArrayList contactNumber;

    @Column(name = "customer_location", length = 100)
    private String customerLocation;

//    @OneToMany(mappedBy = "customer")
//    private Set<Orders> orders;

    @Column(name = "is_active", columnDefinition = "TINYINT default 1")
    private int isActive;
}
