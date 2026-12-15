package com.maxcoolsoft.bookme.dto;

import lombok.*;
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
    private ArrayList contactNumber;
    private String barberDescription;
    private int isActive;
}
