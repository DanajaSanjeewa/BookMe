package com.maxcoolsoft.bookme.service.impl;

import com.maxcoolsoft.bookme.dto.BookingDTO;
import com.maxcoolsoft.bookme.dto.BookingUpdateDTO;

import java.util.List;

public interface BookingServiceInterface {
    String saveBooking(BookingDTO bookingDTO);

    String updateBooking(BookingUpdateDTO bookingUpdateDTO);

    BookingDTO getBookingById(int bookingId);

    List<BookingDTO> getAllBookings();

    String deleteBooking(int id);

    List<BookingDTO> getAllBookingsByActiveStatus(int id);

    String deActivateBooking(int id);
}
