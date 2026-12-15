package com.maxcoolsoft.bookme.service.impl;

import com.maxcoolsoft.bookme.dto.BarberServiceMasterDTO;
import com.maxcoolsoft.bookme.dto.BarberServiceMasterUpdateDTO;

import java.util.List;

public interface BarberServiceMasterServiceInterface {
    String saveBarberServiceMaster(BarberServiceMasterDTO barberServiceMasterDTO);

    String updateBarberServiceMaster(BarberServiceMasterUpdateDTO barberServiceMasterUpdateDTO);

    BarberServiceMasterDTO getBarberServiceMasterById(int barberServiceMasterId);

    List<BarberServiceMasterDTO> getAllBarberServiceMasters();

    String deleteBarberServiceMaster(int id);

    List<BarberServiceMasterDTO> getAllBarberServiceMastersByActiveStatus(int id);

    String deActivateBarberServiceMaster(int id);
}
