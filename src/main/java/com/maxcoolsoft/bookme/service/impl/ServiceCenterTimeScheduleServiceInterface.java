package com.maxcoolsoft.bookme.service.impl;

import com.maxcoolsoft.bookme.dto.ServiceCenterTimeScheduleDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterTimeScheduleUpdateDTO;

import java.util.List;

public interface ServiceCenterTimeScheduleServiceInterface {
    String saveServiceCenterTimeSchedule(ServiceCenterTimeScheduleDTO serviceCenterTimeScheduleDTO);

    String updateServiceCenterTimeSchedule(ServiceCenterTimeScheduleUpdateDTO serviceCenterTimeScheduleUpdateDTO);

    ServiceCenterTimeScheduleDTO getServiceCenterTimeScheduleById(int serviceCenterTimeScheduleID);

    List<ServiceCenterTimeScheduleDTO> getAllServiceCenterTimeSchedules();

    String deleteServiceCenterTimeSchedule(int id);

    List<ServiceCenterTimeScheduleDTO> getAllServiceCenterTimeSchedulesByActiveStatus(int id);

    String deActivateServiceCenterTimeSchedule(int id);
}
