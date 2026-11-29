package com.maxcoolsoft.bookme.service;

import com.maxcoolsoft.bookme.dto.ServiceCenterDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterUpdateDTO;
import com.maxcoolsoft.bookme.entity.ServiceCenter;
import com.maxcoolsoft.bookme.entity.ServiceCenterTimeSchedule;
import com.maxcoolsoft.bookme.repo.ServiceCenterRepo;
import com.maxcoolsoft.bookme.service.impl.ServiceCenterServiceInterface;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCenterService implements ServiceCenterServiceInterface {
    @Autowired
    private ServiceCenterRepo serviceCenterRepo;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public String saveServiceCenter(ServiceCenterDTO serviceCenterDTO) {

        ServiceCenter serviceCenter = modelMapper.map(serviceCenterDTO, ServiceCenter.class);
        serviceCenterRepo.save(serviceCenter);
        return "Service Center Saved";
    }

    @Override
    public String updateServiceCenter(ServiceCenterUpdateDTO serviceCenterUpdateDTO) {
        if(serviceCenterRepo.existsById(serviceCenterUpdateDTO.getServiceCenterId())){
            ServiceCenter serviceCenter = serviceCenterRepo.getReferenceById(serviceCenterUpdateDTO.getServiceCenterId());
            serviceCenter.setServiceCenterAddress(serviceCenterUpdateDTO.getServiceCenterAddress());
            serviceCenter.setServiceCenterEmail(serviceCenterUpdateDTO.getServiceCenterEmail());
            serviceCenter.setServiceCenterNumber(serviceCenterUpdateDTO.getServiceCenterNumber());
            serviceCenter.setServiceCenterLocation(serviceCenterUpdateDTO.getServiceCenterLocation());

            serviceCenterRepo.save(serviceCenter);
            return "Service Center Updated";
        }else{
            throw new RuntimeException("Update Fail.");
        }
    }

    @Override
    public ServiceCenterDTO getServiceCenterById(int serviceCenterId) {
        if(serviceCenterRepo.existsById(serviceCenterId)){
            ServiceCenter serviceCenter = serviceCenterRepo.getReferenceById(serviceCenterId);

            ServiceCenterDTO serviceCenterDTO = modelMapper.map(serviceCenter, ServiceCenterDTO.class);

            return serviceCenterDTO;

//            if we try return in single line code
//            return modelMapper.map(customerRepo.getReferenceById(customerId), CustomerDTO.class);
        }else{
            throw new RuntimeException("Service Center not found.");
        }
    }

    public List<ServiceCenterDTO> getAllServiceCenters() {
        List<ServiceCenter> allServiceCenters = serviceCenterRepo.findAll();
        List<ServiceCenterDTO> serviceCenterDTOS = modelMapper.map(allServiceCenters, new TypeToken<List<ServiceCenterDTO>>(){}.getType());
        return serviceCenterDTOS;
    }

    @Override
    public String deleteServiceCenter(int id) {
        if(serviceCenterRepo.existsById(id)){
            serviceCenterRepo.deleteById(id);
            return id+" Service Center deleted";
        }else{
            throw new RuntimeException("Service Center not found.");
        }
    }

    @Override
    public List<ServiceCenterDTO> getAllServiceCentersByActiveStatus(int id) {
        List<ServiceCenter> allServiceCenters = serviceCenterRepo.findAllByIsActiveEquals(id);
        List<ServiceCenterDTO> serviceCenterDTOS = modelMapper.map(allServiceCenters, new TypeToken<List<ServiceCenterDTO>>(){}.getType());
        return serviceCenterDTOS;
    }

    @Override
    public String deActivateServiceCenter(int serviceCenterId) {
        if(serviceCenterRepo.existsById(serviceCenterId)){
            ServiceCenter serviceCenter = serviceCenterRepo.getReferenceById(serviceCenterId);
            serviceCenter.setIsActive(0);

            serviceCenterRepo.save(serviceCenter);
            return "Service Center De-Activated";
        }else{
            throw new RuntimeException("Service Center not found.");
        }
    }
}
