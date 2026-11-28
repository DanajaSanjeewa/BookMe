package com.maxcoolsoft.bookme.dto;

import lombok.*;

import java.util.ArrayList;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceCenterUpdateDTO {

    private Integer serviceCenterId;
    private String serviceCenterEmail;
    private String serviceCenterAddress;
    private ArrayList serviceCenterNumber;
    private String serviceCenterLocation;

}
