package com.maxcoolsoft.bookme.controller;

import com.maxcoolsoft.bookme.dto.BookingDTO;
import com.maxcoolsoft.bookme.dto.BookingUpdateDTO;
import com.maxcoolsoft.bookme.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/booking")
@CrossOrigin
public class BookingController {
    @Autowired
    private BookingService bookingService;

    @PostMapping("/saveBooking")
    public String saveBookingService(@RequestBody BookingDTO bookingDTO){
       return bookingService.saveBooking(bookingDTO);
    }

    @PutMapping("/updateBooking")
    public String updateBooking(@RequestBody BookingUpdateDTO bookingUpdateDTO){
        return bookingService.updateBooking(bookingUpdateDTO);
    }

    @GetMapping(path = "/get-by-id", params = "bookingId")
    public BookingDTO getBookingById(@RequestParam(value = "bookingId") int bookingId){
        return bookingService.getBookingById(bookingId);
    }

    @GetMapping(
            path = {"/getAllBookings"}
    )
    public List<BookingDTO> getAllBookings(){
        List<BookingDTO> allBookings = bookingService.getAllBookings();
        return allBookings;
    }

    @DeleteMapping(
            path = {"/deleteBooking/{id}"}
    )
    public String deleteBooking(@PathVariable (value = "id") int id){
        return bookingService.deleteBooking(id);
    }

    @GetMapping(
            path = {"/getAllBookingsByActiveStatus/{id}"}
    )
    public List<BookingDTO> getAllBookingsByActiveStatus(@PathVariable (value = "id") int id){
        List<BookingDTO> bookingDTOS = bookingService.getAllBookingsByActiveStatus(id);
        return bookingDTOS;
    }

    @PutMapping(
            path = {"/deActivateBooking/{id}"}
    )
    public String deActivateBooking(@PathVariable (value = "id") int id){
        return bookingService.deActivateBooking(id);
    }
}
