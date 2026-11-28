package com.maxcoolsoft.bookme.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class BarberServiceSlotUpdateDTO {

    private Integer barberServiceSlotId;
    private String barberServiceSlotDescription;
    private String serviceCenterTimeScheduleId;
    private String barberId;

    //    private String barberLocation;
    //    private Set<Orders> orders;

}
