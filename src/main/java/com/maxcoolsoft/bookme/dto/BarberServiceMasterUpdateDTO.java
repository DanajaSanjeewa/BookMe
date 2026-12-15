package com.maxcoolsoft.bookme.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class BarberServiceMasterUpdateDTO {
    private Integer barberServiceMasterId;
    private int serviceCenterServiceListId;
    private int barberId;
    private int isActive;
}
