package com.maxcoolsoft.bookme.service;

import com.maxcoolsoft.bookme.dto.*;
import com.maxcoolsoft.bookme.entity.BarberServiceSlot;
import com.maxcoolsoft.bookme.entity.BarberServiceSlot;
import com.maxcoolsoft.bookme.entity.ServiceCenter;
import com.maxcoolsoft.bookme.repo.BarberServiceSlotRepo;
import com.maxcoolsoft.bookme.service.impl.BarberServiceSlotServiceInterface;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarberServiceSlotService implements BarberServiceSlotServiceInterface {
    @Autowired
    private BarberServiceSlotRepo barberServiceSlotRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public String saveBarberServiceSlot(BarberServiceSlotDTO barberServiceSlotDTO) {
        BarberServiceSlot barberServiceSlot = modelMapper.map(barberServiceSlotDTO, BarberServiceSlot.class);
        barberServiceSlotRepo.save(barberServiceSlot);
        return "Barber Service Slot Saved";
    }

    @Override
    public String updateBarberServiceSlot(BarberServiceSlotUpdateDTO barberServiceSlotUpdateDTO) {
        if(barberServiceSlotRepo.existsById(barberServiceSlotUpdateDTO.getBarberServiceSlotId())){
            BarberServiceSlot barberServiceSlot = barberServiceSlotRepo.getReferenceById(barberServiceSlotUpdateDTO.getBarberServiceSlotId());
            barberServiceSlot.setBarberServiceSlotDescription(barberServiceSlotUpdateDTO.getBarberServiceSlotDescription());
            barberServiceSlot.setServiceCenterTimeScheduleId(barberServiceSlotUpdateDTO.getServiceCenterTimeScheduleId());
            barberServiceSlot.setBarberId(barberServiceSlotUpdateDTO.getBarberId());

            barberServiceSlotRepo.save(barberServiceSlot);
            return "Barber Service Slot Schedule Updated";
        }else{
            throw new RuntimeException("Update Fail.");
        }
    }

    @Override
    public BarberServiceSlotDTO getBarberServiceSlotById(int barberServiceSlotId) {
        if(barberServiceSlotRepo.existsById(barberServiceSlotId)){
            BarberServiceSlot barberServiceSlot = barberServiceSlotRepo.getReferenceById(barberServiceSlotId);
            BarberServiceSlotDTO barberServiceSlotDTO = modelMapper.map(barberServiceSlot, BarberServiceSlotDTO.class);

            return barberServiceSlotDTO;

//            if we try return in single line code
//            return modelMapper.map(barberServiceSlotRepo.getReferenceById(serviceCenterDateScheduleId), barberServiceSlotUpdateDTO.class);
        }else{
            throw new RuntimeException("Barber Service Slot Schedule not found.");
        }
    }

    @Override
    public List<BarberServiceSlotDTO> getAllBarberServiceSlots() {
        List<BarberServiceSlot> allBarberServiceSlots = barberServiceSlotRepo.findAll();
        List<BarberServiceSlotDTO> barberServiceSlots = modelMapper.map(allBarberServiceSlots, new TypeToken<List<BarberServiceSlotDTO>>(){}.getType());
        return barberServiceSlots;
    }

    @Override
    public String deleteBarberServiceSlot(int id) {
        if(barberServiceSlotRepo.existsById(id)){
            barberServiceSlotRepo.deleteById(id);
            return id+"Barber Service Slot Deleted";
        }else{
            throw new RuntimeException("Barber Service Slot not found.");
        }
    }

    @Override
    public List<BarberServiceSlotDTO> getAllBarberServiceSlotsByActiveStatus(int id) {
        List<BarberServiceSlot> allBarberServiceSlots = barberServiceSlotRepo.findAll();
        List<BarberServiceSlotDTO> barberServiceSlots = modelMapper.map(allBarberServiceSlots, new TypeToken<List<BarberServiceSlotDTO>>(){}.getType());
        return barberServiceSlots;
    }

    @Override
    public String deActivateBarberServiceSlot(int barberServiceSlotId) {
        if(barberServiceSlotRepo.existsById(barberServiceSlotId)){
            BarberServiceSlot barberServiceSlot = barberServiceSlotRepo.getReferenceById(barberServiceSlotId);
            barberServiceSlot.setIsActive(0);

            barberServiceSlotRepo.save(barberServiceSlot);
            return "Barber Service De-Activated";
        }else{
            throw new RuntimeException("Barber Service not found.");
        }
    }

}
