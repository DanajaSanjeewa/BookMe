package com.maxcoolsoft.bookme.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceCenterTimeScheduleDTO {

    private Integer serviceCenterTimeScheduleId;
    // Foreign key need to add from ServiceCenterDateSchedule
    private Integer serviceCenterTimeScheduleDate_Id;
    private String serviceCenterTimeScheduleOpeningTime;
    private String serviceCenterTimeScheduleClosingTime;
    private int isActive;

}
