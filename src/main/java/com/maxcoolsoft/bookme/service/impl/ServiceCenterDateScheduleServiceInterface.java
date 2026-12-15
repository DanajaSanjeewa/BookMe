package com.maxcoolsoft.bookme.service.impl;


import com.maxcoolsoft.bookme.dto.ServiceCenterDateScheduleDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterDateScheduleUpdateDTO;

import java.time.LocalDate;
import java.util.List;

public interface ServiceCenterDateScheduleServiceInterface {
    String saveServiceCenterDateSchedule(ServiceCenterDateScheduleDTO serviceCenterDateScheduleDTO);

    String updateServiceCenterDateSchedule(ServiceCenterDateScheduleUpdateDTO serviceCenterDateScheduleUpdateDTO);

    ServiceCenterDateScheduleDTO getServiceCenterDateScheduleById(int serviceCenterDateScheduleID);

    List<ServiceCenterDateScheduleDTO> getAllServiceCenterDateSchedules();

    String deleteServiceCenterDateSchedule(int id);

    List<ServiceCenterDateScheduleDTO> getAllServiceCenterDateSchedulesByActiveStatus(int id);

    String deActivateServiceCenterDateSchedule(int id);
}
