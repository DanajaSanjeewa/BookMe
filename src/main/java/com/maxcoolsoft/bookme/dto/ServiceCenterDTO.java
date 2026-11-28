package com.maxcoolsoft.bookme.dto;

import lombok.*;
import java.util.ArrayList;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceCenterDTO {

    private Integer serviceCenterId;
    private String serviceCenterName;
    private String serviceCenterEmail;
    private String serviceCenterAddress;
    private ArrayList serviceCenterNumber;
    private String serviceCenterLocation;
    private int isActive;

}
