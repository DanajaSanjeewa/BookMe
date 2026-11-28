package com.maxcoolsoft.bookme.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class BarberServiceSlotDTO {
    private Integer barberServiceSlotId;
    private String barberServiceSlotDescription;
    private String serviceCenterTimeScheduleId;
    private String barberId;
    private int isActive;

//    private String barberLocation;
//    private Set<Orders> orders;
}
