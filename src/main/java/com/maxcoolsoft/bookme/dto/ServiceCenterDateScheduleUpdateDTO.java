package com.maxcoolsoft.bookme.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceCenterDateScheduleUpdateDTO {

    private Integer serviceCenterDateScheduleId;
    private Integer serviceCenterId;
    private String serviceCenterDateScheduleDate;

}
