package com.maxcoolsoft.bookme.service;

import com.maxcoolsoft.bookme.dto.BarberDTO;
import com.maxcoolsoft.bookme.dto.BarberUpdateDTO;
import com.maxcoolsoft.bookme.entity.Barber;
import com.maxcoolsoft.bookme.entity.Customer;
import com.maxcoolsoft.bookme.repo.BarberRepo;
import com.maxcoolsoft.bookme.service.impl.BarberServiceInterface;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarberService implements BarberServiceInterface {
    @Autowired
    private BarberRepo barberRepo;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public String saveBarber(BarberDTO barberDTO) {
        Barber barber = modelMapper.map(barberDTO, Barber.class);
        barberRepo.save(barber);
        return "Barber Saved";
    }

    @Override
    public String updateBarber(BarberUpdateDTO barberDTO) {
        if(barberRepo.existsById(barberDTO.getBarberId())){
            Barber barber = barberRepo.getReferenceById(barberDTO.getBarberId());
            barber.setBarberName(barberDTO.getBarberName());
            barber.setBarberEmail(barberDTO.getBarberEmail());
//            barber.setBarberTimeIn(barberDTO.getBarberTimeIn());
//            barber.setBarberTimeOut(barberDTO.getBarberTimeOut());
            barber.setContactNumber(barberDTO.getContactNumber());
            barber.setBarberDescription(barberDTO.getBarberDescription());

            barberRepo.save(barber);
            return "Barber Updated";
        }else{
            throw new RuntimeException("Update Fail.");
        }
    }

    @Override
    public BarberDTO getBarberById(int barberId) {
        if(barberRepo.existsById(barberId)){
            Barber barber = barberRepo.getReferenceById(barberId);
            BarberDTO barberDTO = modelMapper.map(barber, BarberDTO.class);

            return barberDTO;

//            if we try return in single line code
//            return modelMapper.map(barberRepo.getReferenceById(barberId), BarberDTO.class);
        }else{
            throw new RuntimeException("Barber not found.");
        }
    }

    public List<BarberDTO> getAllBarbers() {
        List<Barber> allBarbers = barberRepo.findAll();
        List<BarberDTO> barberDTOS = modelMapper.map(allBarbers, new TypeToken<List<BarberDTO>>(){}.getType());
        return barberDTOS;
    }

    @Override
    public String deleteBarber(int id) {
        if(barberRepo.existsById(id)){
            barberRepo.deleteById(id);
            return id+" Barber deleted";
        }else{
            throw new RuntimeException("Barber not found.");
        }
    }

    @Override
    public List<BarberDTO> getAllBarbersByActiveStatus(int id) {
        List<Barber> allBarbers = barberRepo.findAllByIsActiveEquals(id);
        List<BarberDTO> barberDTOS = modelMapper.map(allBarbers, new TypeToken<List<BarberDTO>>(){}.getType());
        return barberDTOS;
    }

    @Override
    public String deActivateBarber(int barberId) {
        if(barberRepo.existsById(barberId)){
            Barber barber = barberRepo.getReferenceById(barberId);
            barber.setIsActive(0);

            barberRepo.save(barber);
            return "Barber De-Activated";
        }else{
            throw new RuntimeException("Barber not found.");
        }
    }
}
