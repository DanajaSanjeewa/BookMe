package com.maxcoolsoft.bookme.service;

import com.maxcoolsoft.bookme.dto.ServiceCenterServiceListDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterServiceListUpdateDTO;
import com.maxcoolsoft.bookme.entity.ServiceCenterServiceList;
import com.maxcoolsoft.bookme.repo.ServiceCenterServiceListRepo;
import com.maxcoolsoft.bookme.service.impl.ServiceCenterServiceListServiceInterface;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCenterServiceListService implements ServiceCenterServiceListServiceInterface {
    @Autowired
    private ServiceCenterServiceListRepo serviceCenterServiceListRepo;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public String saveServiceCenterServiceList(ServiceCenterServiceListDTO serviceCenterServiceListDTO) {

        ServiceCenterServiceList serviceCenterServiceList = modelMapper.map(serviceCenterServiceListDTO, ServiceCenterServiceList.class);
        serviceCenterServiceListRepo.save(serviceCenterServiceList);
        return "Service Center Service List Saved";
    }

    @Override
    public String updateServiceCenterServiceList(ServiceCenterServiceListUpdateDTO serviceCenterServiceListUpdateDTO) {
        if(serviceCenterServiceListRepo.existsById(serviceCenterServiceListUpdateDTO.getServiceCenterServiceListId())){
            ServiceCenterServiceList serviceCenterServiceList = serviceCenterServiceListRepo.getReferenceById(serviceCenterServiceListUpdateDTO.getServiceCenterServiceListId());
            serviceCenterServiceList.setServiceCenterId(serviceCenterServiceListUpdateDTO.getServiceCenterId());
            serviceCenterServiceList.setServiceMasterId(serviceCenterServiceListUpdateDTO.getServiceMasterId());
            serviceCenterServiceList.setServiceMasterDuration(serviceCenterServiceListUpdateDTO.getServiceMasterDuration());

            serviceCenterServiceListRepo.save(serviceCenterServiceList);
            return "Service Center Service List Updated";
        }else{
            throw new RuntimeException("Update Fail.");
        }
    }

    @Override
    public ServiceCenterServiceListDTO getServiceCenterServiceListById(int serviceCenterServiceListId) {
        if(serviceCenterServiceListRepo.existsById(serviceCenterServiceListId)){
            ServiceCenterServiceList serviceCenterServiceList = serviceCenterServiceListRepo.getReferenceById(serviceCenterServiceListId);

            ServiceCenterServiceListDTO serviceCenterServiceListDTO = modelMapper.map(serviceCenterServiceList, ServiceCenterServiceListDTO.class);

            return serviceCenterServiceListDTO;

//            if we try return in single line code
//            return modelMapper.map(customerRepo.getReferenceById(customerId), CustomerDTO.class);
        }else{
            throw new RuntimeException("Service Center Service List not found.");
        }
    }

    public List<ServiceCenterServiceListDTO> getAllServiceCenterServiceLists() {
        List<ServiceCenterServiceList> allServiceCenterServiceLists = serviceCenterServiceListRepo.findAll();
        List<ServiceCenterServiceListDTO> serviceCenterServiceListDTOS = modelMapper.map(allServiceCenterServiceLists, new TypeToken<List<ServiceCenterServiceListDTO>>(){}.getType());
        return serviceCenterServiceListDTOS;
    }

    @Override
    public String deleteServiceCenterServiceList(int id) {
        if(serviceCenterServiceListRepo.existsById(id)){
            serviceCenterServiceListRepo.deleteById(id);
            return id+" Service Center Service List deleted";
        }else{
            throw new RuntimeException("Service Center Service List not found.");
        }
    }

    @Override
    public List<ServiceCenterServiceListDTO> getAllServiceCenterServiceListsByActiveStatus(int id) {
        List<ServiceCenterServiceList> allServiceCenterServiceLists = serviceCenterServiceListRepo.findAllByIsActiveEquals(id);
        List<ServiceCenterServiceListDTO> serviceCenterServiceListDTOS = modelMapper.map(allServiceCenterServiceLists, new TypeToken<List<ServiceCenterServiceListDTO>>(){}.getType());
        return serviceCenterServiceListDTOS;
    }

    @Override
    public String deActivateServiceCenterServiceList(int serviceCenterServiceListId) {
        if(serviceCenterServiceListRepo.existsById(serviceCenterServiceListId)){
            ServiceCenterServiceList serviceCenterServiceList = serviceCenterServiceListRepo.getReferenceById(serviceCenterServiceListId);
            serviceCenterServiceList.setIsActive(0);

            serviceCenterServiceListRepo.save(serviceCenterServiceList);
            return "Service Center Service List De-Activated";
        }else{
            throw new RuntimeException("Service Center Service List not found.");
        }
    }
}
