package com.maxcoolsoft.bookme.service.impl;

import com.maxcoolsoft.bookme.dto.ServiceCenterDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterUpdateDTO;

import java.util.List;

public interface ServiceCenterServiceInterface {
    String saveServiceCenter(ServiceCenterDTO serviceCenterDTO);

    String updateServiceCenter(ServiceCenterUpdateDTO serviceCenterUpdateDTO);

    ServiceCenterDTO getServiceCenterById(int serviceCenterId);

    List<ServiceCenterDTO> getAllServiceCenters();

    String deleteServiceCenter(int id);

    List<ServiceCenterDTO> getAllServiceCentersByActiveStatus(int id);

    String deActivateServiceCenter(int id);
}
