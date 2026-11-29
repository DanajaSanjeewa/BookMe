package com.maxcoolsoft.bookme.service;

import com.maxcoolsoft.bookme.dto.ServiceCenterTimeScheduleDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterTimeScheduleUpdateDTO;
import com.maxcoolsoft.bookme.entity.ServiceCenterDateSchedule;
import com.maxcoolsoft.bookme.entity.ServiceCenterTimeSchedule;
import com.maxcoolsoft.bookme.repo.ServiceCenterTimeScheduleRepo;
import com.maxcoolsoft.bookme.service.impl.ServiceCenterTimeScheduleServiceInterface;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCenterTimeScheduleService implements ServiceCenterTimeScheduleServiceInterface {
    @Autowired
    private ServiceCenterTimeScheduleRepo serviceCenterTimeScheduleRepo;
    @Autowired
    private ModelMapper modelMapper;
    
    @Override
    public String saveServiceCenterTimeSchedule(ServiceCenterTimeScheduleDTO serviceCenterTimeScheduleDTO) {
        ServiceCenterTimeSchedule serviceCenterTimeSchedule = modelMapper.map(serviceCenterTimeScheduleDTO, ServiceCenterTimeSchedule.class);
        serviceCenterTimeScheduleRepo.save(serviceCenterTimeSchedule);
        return "Service Center Time Saved";
    }

    @Override
    public String updateServiceCenterTimeSchedule(ServiceCenterTimeScheduleUpdateDTO serviceCenterTimeScheduleUpdateDTO) {
        if(serviceCenterTimeScheduleRepo.existsById(serviceCenterTimeScheduleUpdateDTO.getServiceCenterTimeScheduleId())){
            ServiceCenterTimeSchedule serviceCenterTimeSchedule = serviceCenterTimeScheduleRepo.getReferenceById(serviceCenterTimeScheduleUpdateDTO.getServiceCenterTimeScheduleId());
            serviceCenterTimeSchedule.setServiceCenterTimeScheduleDateId(serviceCenterTimeScheduleUpdateDTO.getServiceCenterTimeScheduleDateId());
            serviceCenterTimeSchedule.setServiceCenterTimeScheduleOpeningTime(serviceCenterTimeScheduleUpdateDTO.getServiceCenterTimeScheduleOpeningTime());
            serviceCenterTimeSchedule.setServiceCenterTimeScheduleClosingTime(serviceCenterTimeScheduleUpdateDTO.getServiceCenterTimeScheduleClosingTime());

            serviceCenterTimeScheduleRepo.save(serviceCenterTimeSchedule);
            return "Service Center Time Schedule Updated";
        }else{
            throw new RuntimeException("Update Fail.");
        }
    }

    @Override
    public ServiceCenterTimeScheduleDTO getServiceCenterTimeScheduleById(int serviceCenterTimeScheduleId) {
        if(serviceCenterTimeScheduleRepo.existsById(serviceCenterTimeScheduleId)){
            ServiceCenterTimeSchedule serviceCenterTimeSchedule = serviceCenterTimeScheduleRepo.getReferenceById(serviceCenterTimeScheduleId);
            ServiceCenterTimeScheduleDTO serviceCenterTimeScheduleDTO = modelMapper.map(serviceCenterTimeSchedule, ServiceCenterTimeScheduleDTO.class);

            return serviceCenterTimeScheduleDTO;

//            if we try return in single line code
//            return modelMapper.map(serviceCenterTimeScheduleRepo.getReferenceById(serviceCenterDateScheduleId), ServiceCenterTimeScheduleDTO.class);
        }else{
            throw new RuntimeException("Service Center Time Schedule not found.");
        }
    }

    @Override
    public List<ServiceCenterTimeScheduleDTO> getAllServiceCenterTimeSchedules() {
        List<ServiceCenterTimeSchedule> allServiceCenterTimeSchedules = serviceCenterTimeScheduleRepo.findAll();
        List<ServiceCenterTimeScheduleDTO> serviceCenterTimeScheduleDTOS = modelMapper.map(allServiceCenterTimeSchedules, new TypeToken<List<ServiceCenterTimeScheduleDTO>>(){}.getType());
        return serviceCenterTimeScheduleDTOS;
    }

    @Override
    public String deleteServiceCenterTimeSchedule(int id) {
        if(serviceCenterTimeScheduleRepo.existsById(id)){
            serviceCenterTimeScheduleRepo.deleteById(id);
            return id+" Service Center Time Schedule deleted";
        }else{
            throw new RuntimeException("Service Center Time Schedule not found.");
        }
    }

    @Override
    public List<ServiceCenterTimeScheduleDTO> getAllServiceCenterTimeSchedulesByActiveStatus(int id) {
        List<ServiceCenterTimeSchedule> allServiceCenterTimeSchedules = serviceCenterTimeScheduleRepo.findAllByIsActiveEquals(id);
        List<ServiceCenterTimeScheduleDTO> serviceCenterTimeScheduleDTOS = modelMapper.map(allServiceCenterTimeSchedules, new TypeToken<List<ServiceCenterTimeScheduleDTO>>(){}.getType());
        return serviceCenterTimeScheduleDTOS;
    }

    @Override
    public String deActivateServiceCenterTimeSchedule(int serviceCenterTimeScheduleId) {
        if(serviceCenterTimeScheduleRepo.existsById(serviceCenterTimeScheduleId)){
            ServiceCenterTimeSchedule serviceCenterTimeSchedule = serviceCenterTimeScheduleRepo.getReferenceById(serviceCenterTimeScheduleId);
            serviceCenterTimeSchedule.setIsActive(0);

            serviceCenterTimeScheduleRepo.save(serviceCenterTimeSchedule);
            return "Service Center Time Schedule De-Activated";
        }else{
            throw new RuntimeException("Service Center Time Schedule not found.");
        }
    }
}
