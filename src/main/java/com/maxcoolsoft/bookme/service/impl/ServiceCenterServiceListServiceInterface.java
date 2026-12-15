package com.maxcoolsoft.bookme.service.impl;

import com.maxcoolsoft.bookme.dto.ServiceCenterServiceListDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterServiceListUpdateDTO;

import java.util.List;

public interface ServiceCenterServiceListServiceInterface {
    String saveServiceCenterServiceList(ServiceCenterServiceListDTO serviceCenterServiceListDTO);

    String updateServiceCenterServiceList(ServiceCenterServiceListUpdateDTO serviceCenterServiceListUpdateDTO);

    ServiceCenterServiceListDTO getServiceCenterServiceListById(int serviceCenterServiceListId);

    List<ServiceCenterServiceListDTO> getAllServiceCenterServiceLists();

    String deleteServiceCenterServiceList(int id);

    List<ServiceCenterServiceListDTO> getAllServiceCenterServiceListsByActiveStatus(int id);

    String deActivateServiceCenterServiceList(int id);
}
