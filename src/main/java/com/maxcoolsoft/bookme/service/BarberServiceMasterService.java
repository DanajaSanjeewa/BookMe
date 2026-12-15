package com.maxcoolsoft.bookme.service;

import com.maxcoolsoft.bookme.dto.BarberServiceMasterDTO;
import com.maxcoolsoft.bookme.dto.BarberServiceMasterUpdateDTO;
import com.maxcoolsoft.bookme.entity.BarberServiceMaster;
import com.maxcoolsoft.bookme.repo.BarberServiceMasterRepo;
import com.maxcoolsoft.bookme.service.impl.BarberServiceMasterServiceInterface;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarberServiceMasterService implements BarberServiceMasterServiceInterface {
    @Autowired
    private BarberServiceMasterRepo barberServiceMasterRepo;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public String saveBarberServiceMaster(BarberServiceMasterDTO barberServiceMasterDTO) {

        BarberServiceMaster barberServiceMaster = modelMapper.map(barberServiceMasterDTO, BarberServiceMaster.class);
        barberServiceMasterRepo.save(barberServiceMaster);
        return "Barber Service Master Saved";
    }

    @Override
    public String updateBarberServiceMaster(BarberServiceMasterUpdateDTO barberServiceMasterUpdateDTO) {
        if(barberServiceMasterRepo.existsById(barberServiceMasterUpdateDTO.getBarberServiceMasterId())){
            BarberServiceMaster barberServiceMaster = barberServiceMasterRepo.getReferenceById(barberServiceMasterUpdateDTO.getBarberServiceMasterId());
            barberServiceMaster.setServiceCenterServiceListId(barberServiceMasterUpdateDTO.getServiceCenterServiceListId());
            barberServiceMaster.setBarberId(barberServiceMasterUpdateDTO.getBarberId());

            barberServiceMasterRepo.save(barberServiceMaster);
            return "Barber Service Master Updated";
        }else{
            throw new RuntimeException("Update Fail.");
        }
    }

    @Override
    public BarberServiceMasterDTO getBarberServiceMasterById(int barberServiceMasterId) {
        if(barberServiceMasterRepo.existsById(barberServiceMasterId)){
            BarberServiceMaster barberServiceMaster = barberServiceMasterRepo.getReferenceById(barberServiceMasterId);

            BarberServiceMasterDTO barberServiceMasterDTO = modelMapper.map(barberServiceMaster, BarberServiceMasterDTO.class);

            return barberServiceMasterDTO;

//            if we try return in single line code
//            return modelMapper.map(customerRepo.getReferenceById(customerId), CustomerDTO.class);
        }else{
            throw new RuntimeException("Barber Service Master not found.");
        }
    }

    public List<BarberServiceMasterDTO> getAllBarberServiceMasters() {
        List<BarberServiceMaster> allBarberServiceMasters = barberServiceMasterRepo.findAll();
        List<BarberServiceMasterDTO> barberServiceMasterDTOS = modelMapper.map(allBarberServiceMasters, new TypeToken<List<BarberServiceMasterDTO>>(){}.getType());
        return barberServiceMasterDTOS;
    }

    @Override
    public String deleteBarberServiceMaster(int id) {
        if(barberServiceMasterRepo.existsById(id)){
            barberServiceMasterRepo.deleteById(id);
            return id+" Barber Service Master deleted";
        }else{
            throw new RuntimeException("Barber Service Master not found.");
        }
    }

    @Override
    public List<BarberServiceMasterDTO> getAllBarberServiceMastersByActiveStatus(int id) {
        List<BarberServiceMaster> allBarberServiceMasters = barberServiceMasterRepo.findAllByIsActiveEquals(id);
        List<BarberServiceMasterDTO> barberServiceMasterDTOS = modelMapper.map(allBarberServiceMasters, new TypeToken<List<BarberServiceMasterDTO>>(){}.getType());
        return barberServiceMasterDTOS;
    }

    @Override
    public String deActivateBarberServiceMaster(int barberServiceMasterId) {
        if(barberServiceMasterRepo.existsById(barberServiceMasterId)){
            BarberServiceMaster barberServiceMaster = barberServiceMasterRepo.getReferenceById(barberServiceMasterId);
            barberServiceMaster.setIsActive(0);

            barberServiceMasterRepo.save(barberServiceMaster);
            return "Barber Service Master De-Activated";
        }else{
            throw new RuntimeException(" Barber Service Master not found.");
        }
    }
}
