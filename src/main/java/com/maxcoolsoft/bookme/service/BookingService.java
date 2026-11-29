package com.maxcoolsoft.bookme.service;

import com.maxcoolsoft.bookme.dto.BookingDTO;
import com.maxcoolsoft.bookme.dto.BookingUpdateDTO;
import com.maxcoolsoft.bookme.entity.BarberServiceSlot;
import com.maxcoolsoft.bookme.entity.Booking;
import com.maxcoolsoft.bookme.repo.BookingRepo;
import com.maxcoolsoft.bookme.service.impl.BookingServiceInterface;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService implements BookingServiceInterface {
    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public String saveBooking(BookingDTO bookingDTO) {
        Booking booking = modelMapper.map(bookingDTO, Booking.class);
        bookingRepo.save(booking);
        return "Booking Saved";
    }

    @Override
    public String updateBooking(BookingUpdateDTO bookingUpdateDTO) {
        if(bookingRepo.existsById(bookingUpdateDTO.getBookingId())){
            Booking booking = bookingRepo.getReferenceById(bookingUpdateDTO.getBookingId());
            booking.setBookingDate(bookingUpdateDTO.getBookingDate());
            booking.setBarberServiceSlotId(bookingUpdateDTO.getBarberServiceSlotId());
            booking.setCustomerId(bookingUpdateDTO.getCustomerId());

            bookingRepo.save(booking);
            return "Booking Schedule Updated";
        }else{
            throw new RuntimeException("Update Fail.");
        }
    }

    @Override
    public BookingDTO getBookingById(int bookingId) {
        if(bookingRepo.existsById(bookingId)){
            Booking booking = bookingRepo.getReferenceById(bookingId);
            BookingDTO bookingDTO = modelMapper.map(booking, BookingDTO.class);

            return bookingDTO;

//            if we try return in single line code
//            return modelMapper.map(bookingRepo.getReferenceById(serviceCenterDateScheduleId), BookingUpdateDTO.class);
        }else{
            throw new RuntimeException("Booking Schedule not found.");
        }
    }

    @Override
    public List<BookingDTO> getAllBookings() {
        List<Booking> allBooking = bookingRepo.findAll();
        List<BookingDTO> bookingDTOS = modelMapper.map(allBooking, new TypeToken<List<BookingDTO>>(){}.getType());
        return bookingDTOS;
    }

    @Override
    public String deleteBooking(int id) {
        if(bookingRepo.existsById(id)){
            bookingRepo.deleteById(id);
            return id+"Booking Deleted";
        }else{
            throw new RuntimeException("Booking not found.");
        }
    }

    @Override
    public List<BookingDTO> getAllBookingsByActiveStatus(int id) {
        List<Booking> allBooking = bookingRepo.findAll();
        List<BookingDTO> bookingDTOS = modelMapper.map(allBooking, new TypeToken<List<BookingDTO>>(){}.getType());
        return bookingDTOS;
    }

    @Override
    public String deActivateBooking(int bookingId) {
        if(bookingRepo.existsById(bookingId)){
            Booking booking = bookingRepo.getReferenceById(bookingId);
            booking.setIsActive(0);

            bookingRepo.save(booking);
            return "Booking De-Activated";
        }else{
            throw new RuntimeException("Booking not found.");
        }
    }
}
