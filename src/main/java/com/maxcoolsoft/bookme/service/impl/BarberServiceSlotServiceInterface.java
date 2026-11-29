package com.maxcoolsoft.bookme.service.impl;

import com.maxcoolsoft.bookme.dto.*;

import java.util.List;

public interface BarberServiceSlotServiceInterface {
    String saveBarberServiceSlot(BarberServiceSlotDTO barberServiceSlotDTO);

    String updateBarberServiceSlot(BarberServiceSlotUpdateDTO barberServiceSlotUpdateDTO);

    BarberServiceSlotDTO getBarberServiceSlotById(int barberServiceSlotID);

    List<BarberServiceSlotDTO> getAllBarberServiceSlots();

    String deleteBarberServiceSlot(int id);

    List<BarberServiceSlotDTO> getAllBarberServiceSlotsByActiveStatus(int id);

    String deActivateBarberServiceSlot(int id);
}
