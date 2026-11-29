package com.maxcoolsoft.bookme.service;

import com.maxcoolsoft.bookme.dto.ServiceCenterDateScheduleDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterDateScheduleUpdateDTO;
import com.maxcoolsoft.bookme.entity.Barber;
import com.maxcoolsoft.bookme.entity.ServiceCenterDateSchedule;
import com.maxcoolsoft.bookme.repo.ServiceCenterDateScheduleRepo;
import com.maxcoolsoft.bookme.service.impl.ServiceCenterDateScheduleServiceInterface;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCenterDateScheduleService implements ServiceCenterDateScheduleServiceInterface {
    @Autowired
    private ServiceCenterDateScheduleRepo serviceCenterDateScheduleRepo;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public String saveServiceCenterDateSchedule(ServiceCenterDateScheduleDTO serviceCenterDateScheduleDTO) {
        ServiceCenterDateSchedule serviceCenterDateSchedule = modelMapper.map(serviceCenterDateScheduleDTO, ServiceCenterDateSchedule.class);
        serviceCenterDateScheduleRepo.save(serviceCenterDateSchedule);
        return "Service Center Date Schedule Saved";
    }

    @Override
    public String updateServiceCenterDateSchedule(ServiceCenterDateScheduleUpdateDTO serviceCenterDateScheduleUpdateDTO) {
        if(serviceCenterDateScheduleRepo.existsById(serviceCenterDateScheduleUpdateDTO.getServiceCenterDateScheduleId())){
            ServiceCenterDateSchedule serviceCenterDateSchedule = serviceCenterDateScheduleRepo.getReferenceById(serviceCenterDateScheduleUpdateDTO.getServiceCenterDateScheduleId());
            serviceCenterDateSchedule.setServiceCenterDateScheduleDate(serviceCenterDateScheduleUpdateDTO.getServiceCenterDateScheduleDate());
            serviceCenterDateSchedule.setServiceCenterId(serviceCenterDateScheduleUpdateDTO.getServiceCenterId());

            serviceCenterDateScheduleRepo.save(serviceCenterDateSchedule);
            return "Service Center Date Schedule Updated";
        }else{
            throw new RuntimeException("Update Fail.");
        }
    }

    @Override
    public ServiceCenterDateScheduleDTO getServiceCenterDateScheduleById(int serviceCenterDateScheduleId) {
        if(serviceCenterDateScheduleRepo.existsById(serviceCenterDateScheduleId)){
            ServiceCenterDateSchedule serviceCenterDateSchedule = serviceCenterDateScheduleRepo.getReferenceById(serviceCenterDateScheduleId);
            ServiceCenterDateScheduleDTO serviceCenterDateScheduleDTO = modelMapper.map(serviceCenterDateSchedule, ServiceCenterDateScheduleDTO.class);

            return serviceCenterDateScheduleDTO;

//            if we try return in single line code
//            return modelMapper.map(serviceCenterDateScheduleRepo.getReferenceById(serviceCenterDateScheduleId), ServiceCenterDateScheduleDTO.class);
        }else{
            throw new RuntimeException("Service Center Date Schedule not found.");
        }
    }

    @Override
    public List<ServiceCenterDateScheduleDTO> getAllServiceCenterDateSchedules() {
        List<ServiceCenterDateSchedule> allServiceCenterDateSchedules = serviceCenterDateScheduleRepo.findAll();
        List<ServiceCenterDateScheduleDTO> serviceCenterDateScheduleDTOS = modelMapper.map(allServiceCenterDateSchedules, new TypeToken<List<ServiceCenterDateScheduleDTO>>(){}.getType());
        return serviceCenterDateScheduleDTOS;
    }

    @Override
    public String deleteServiceCenterDateSchedule(int id) {
        if(serviceCenterDateScheduleRepo.existsById(id)){
            serviceCenterDateScheduleRepo.deleteById(id);
            return id+" Service Center Date Schedule deleted";
        }else{
            throw new RuntimeException("Service Center Date Schedule not found.");
        }
    }

    @Override
    public List<ServiceCenterDateScheduleDTO> getAllServiceCenterDateSchedulesByActiveStatus(int id) {
        List<ServiceCenterDateSchedule> allServiceCenterDateSchedules = serviceCenterDateScheduleRepo.findAllByIsActiveEquals(id);
        List<ServiceCenterDateScheduleDTO> serviceCenterDateScheduleDTOS = modelMapper.map(allServiceCenterDateSchedules, new TypeToken<List<ServiceCenterDateScheduleDTO>>(){}.getType());
        return serviceCenterDateScheduleDTOS;
    }

    @Override
    public String deActivateServiceCenterDateSchedule(int serviceCenterDateScheduleId) {
        if(serviceCenterDateScheduleRepo.existsById(serviceCenterDateScheduleId)){
            ServiceCenterDateSchedule serviceCenterDateSchedule = serviceCenterDateScheduleRepo.getReferenceById(serviceCenterDateScheduleId);
            serviceCenterDateSchedule.setIsActive(0);

            serviceCenterDateScheduleRepo.save(serviceCenterDateSchedule);
            return "Service Center Date Schedule De-Activated";
        }else{
            throw new RuntimeException("Service Center Date Schedule not found.");
        }
    }
}
