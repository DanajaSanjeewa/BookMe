package com.maxcoolsoft.bookme.service.impl;

import com.maxcoolsoft.bookme.dto.BarberDTO;
import com.maxcoolsoft.bookme.dto.BarberUpdateDTO;

import java.util.List;

public interface BarberServiceInterface {
    String saveBarber(BarberDTO barberDTO);

    String updateBarber(BarberUpdateDTO barberUpdateDTO);

    BarberDTO getBarberById(int barberId);

    List<BarberDTO> getAllBarbers();

    String deleteBarber(int id);

    List<BarberDTO> getAllBarbersByActiveStatus(int id);

    String deActivateBarber(int id);
}
