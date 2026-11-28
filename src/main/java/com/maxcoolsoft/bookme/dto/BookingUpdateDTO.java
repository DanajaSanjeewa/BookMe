package com.maxcoolsoft.bookme.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class BookingUpdateDTO {
    private Integer bookingId;
    private String bookingDate;
    private String barberServiceSlotId;
    private String customerId;

//    private Set<ServiceCenter> serviceCenter;
//    private String bookingOpeningTime;
//    private String bookingClosingTime;

}
