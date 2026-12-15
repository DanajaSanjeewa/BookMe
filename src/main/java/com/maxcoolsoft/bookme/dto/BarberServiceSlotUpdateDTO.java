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
    private int serviceCenterTimeScheduleId;
    private int barberId;

}
