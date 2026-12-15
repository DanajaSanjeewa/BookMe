package com.maxcoolsoft.bookme.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceCenterServiceListUpdateDTO {
    private Integer serviceCenterServiceListId;
    private int serviceCenterId;
    private int serviceMasterId;
    private String serviceMasterDuration;
    private int isActive;
}
