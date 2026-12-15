package com.maxcoolsoft.bookme.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ServiceMasterUpdateDTO {
    private Integer serviceMasterId;
    private String serviceMasterName;
    private int isActive;
}
