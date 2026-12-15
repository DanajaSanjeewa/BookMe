package com.maxcoolsoft.bookme.service.impl;

import com.maxcoolsoft.bookme.dto.ServiceMasterDTO;
import com.maxcoolsoft.bookme.dto.ServiceMasterUpdateDTO;

import java.util.List;

public interface ServiceMasterServiceInterface {
    String saveServiceMaster(ServiceMasterDTO serviceMasterDTO);

    String updateServiceMaster(ServiceMasterUpdateDTO serviceMasterUpdateDTO);

    ServiceMasterDTO getServiceMasterById(int serviceMasterId);

    List<ServiceMasterDTO> getAllServiceMasters();

    String deleteServiceMaster(int id);

    List<ServiceMasterDTO> getAllServiceMastersByActiveStatus(int id);

    String deActivateServiceMaster(int id);
}
