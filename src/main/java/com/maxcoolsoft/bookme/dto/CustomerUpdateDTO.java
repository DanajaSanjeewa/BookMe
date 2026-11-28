package com.maxcoolsoft.bookme.dto;

import lombok.*;

import java.util.ArrayList;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class CustomerUpdateDTO {

    private Integer customerId;
    private String customerAddress;
    private String customerEmail;
    private ArrayList contactNumber;
    private String customerLocation;

}
