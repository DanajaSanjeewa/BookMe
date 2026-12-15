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
    private int barberServiceSlotId;
    private int barberServiceMasterId;
    private int customerId;

}
