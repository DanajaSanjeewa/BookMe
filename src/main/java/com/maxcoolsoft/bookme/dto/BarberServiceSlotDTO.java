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
    private int serviceCenterTimeScheduleId;
    private int barberId;
    private int isActive;
}
