package com.maxcoolsoft.bookme.dto;

import lombok.*;

import java.util.ArrayList;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class CustomerDTO {

    private Integer customerId;
    private String customerName;
    private String customerAddress;
    private String customerEmail;
    private ArrayList contactNumber;
    private String customerLocation;
    private int isActive;

}
