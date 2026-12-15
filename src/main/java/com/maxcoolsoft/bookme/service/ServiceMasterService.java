package com.maxcoolsoft.bookme.service;

import com.maxcoolsoft.bookme.dto.ServiceMasterDTO;
import com.maxcoolsoft.bookme.dto.ServiceMasterUpdateDTO;
import com.maxcoolsoft.bookme.entity.ServiceMaster;
import com.maxcoolsoft.bookme.repo.ServiceMasterRepo;
import com.maxcoolsoft.bookme.service.impl.ServiceMasterServiceInterface;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceMasterService implements ServiceMasterServiceInterface {
    @Autowired
    private ServiceMasterRepo serviceMasterRepo;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public String saveServiceMaster(ServiceMasterDTO serviceMasterDTO) {

        ServiceMaster serviceMaster = modelMapper.map(serviceMasterDTO, ServiceMaster.class);
        serviceMasterRepo.save(serviceMaster);
        return "Service Master Saved";
    }

    @Override
    public String updateServiceMaster(ServiceMasterUpdateDTO serviceMasterUpdateDTO) {
        if(serviceMasterRepo.existsById(serviceMasterUpdateDTO.getServiceMasterId())){
            ServiceMaster serviceMaster = serviceMasterRepo.getReferenceById(serviceMasterUpdateDTO.getServiceMasterId());
            serviceMaster.setServiceMasterName(serviceMasterUpdateDTO.getServiceMasterName());

            serviceMasterRepo.save(serviceMaster);
            return "Service Master Updated";
        }else{
            throw new RuntimeException("Update Fail.");
        }
    }

    @Override
    public ServiceMasterDTO getServiceMasterById(int serviceMasterId) {
        if(serviceMasterRepo.existsById(serviceMasterId)){
            ServiceMaster serviceMaster = serviceMasterRepo.getReferenceById(serviceMasterId);

            ServiceMasterDTO serviceMasterDTO = modelMapper.map(serviceMaster, ServiceMasterDTO.class);

            return serviceMasterDTO;

//            if we try return in single line code
//            return modelMapper.map(customerRepo.getReferenceById(customerId), CustomerDTO.class);
        }else{
            throw new RuntimeException("Service Master not found.");
        }
    }

    public List<ServiceMasterDTO> getAllServiceMasters() {
        List<ServiceMaster> allServiceMasters = serviceMasterRepo.findAll();
        List<ServiceMasterDTO> serviceMasterDTOS = modelMapper.map(allServiceMasters, new TypeToken<List<ServiceMasterDTO>>(){}.getType());
        return serviceMasterDTOS;
    }

    @Override
    public String deleteServiceMaster(int id) {
        if(serviceMasterRepo.existsById(id)){
            serviceMasterRepo.deleteById(id);
            return id+" Service Master deleted";
        }else{
            throw new RuntimeException("Service Master not found.");
        }
    }

    @Override
    public List<ServiceMasterDTO> getAllServiceMastersByActiveStatus(int id) {
        List<ServiceMaster> allServiceMasters = serviceMasterRepo.findAllByIsActiveEquals(id);
        List<ServiceMasterDTO> serviceMasterDTOS = modelMapper.map(allServiceMasters, new TypeToken<List<ServiceMasterDTO>>(){}.getType());
        return serviceMasterDTOS;
    }

    @Override
    public String deActivateServiceMaster(int serviceMasterId) {
        if(serviceMasterRepo.existsById(serviceMasterId)){
            ServiceMaster serviceMaster = serviceMasterRepo.getReferenceById(serviceMasterId);
            serviceMaster.setIsActive(0);

            serviceMasterRepo.save(serviceMaster);
            return "Service Master De-Activated";
        }else{
            throw new RuntimeException("Service Master not found.");
        }
    }
}
