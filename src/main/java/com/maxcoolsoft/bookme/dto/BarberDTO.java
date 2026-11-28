package com.maxcoolsoft.bookme.dto;

import lombok.*;
import java.sql.Time;
import java.util.ArrayList;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class BarberDTO {
    private Integer barberId;
    private String barberName;
    private String barberEmail;
//    private Time barberTimeIn;
//    private Time barberTimeOut;
    private ArrayList contactNumber;
    private String barberDescription;
    private int isActive;
}
