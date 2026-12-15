package com.maxcoolsoft.bookme.controller;

import com.maxcoolsoft.bookme.dto.ServiceCenterDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterDateScheduleDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterTimeScheduleDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterTimeScheduleUpdateDTO;
import com.maxcoolsoft.bookme.entity.ServiceCenterDateSchedule;
import com.maxcoolsoft.bookme.service.ServiceCenterDateScheduleService;
import com.maxcoolsoft.bookme.service.ServiceCenterTimeScheduleService;
import com.maxcoolsoft.bookme.util.DateHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("api/v1/service_center_date_schedule")
@CrossOrigin
public class ServiceCenterTimeScheduleController {
    @Autowired
    private ServiceCenterTimeScheduleService serviceCenterTimeScheduleService;

    @Autowired
    private ServiceCenterDateScheduleService serviceCenterDateScheduleService;

    @PostMapping("/saveServiceCenterTimeSchedule")
    public String saveServiceCenterTimeSchedule(@RequestBody ServiceCenterTimeScheduleDTO serviceCenterDateScheduleDTO){
        return serviceCenterTimeScheduleService.saveServiceCenterTimeSchedule(serviceCenterDateScheduleDTO);
    }

    @PutMapping("/updateServiceCenterTimeSchedule")
    public String updateServiceCenterTimeSchedule(@RequestBody ServiceCenterTimeScheduleUpdateDTO serviceCenterDateScheduleUpdateDTO){
        return serviceCenterTimeScheduleService.updateServiceCenterTimeSchedule(serviceCenterDateScheduleUpdateDTO);
    }

    @GetMapping(path = "/get-by-id", params = "serviceCenterTimeScheduleId")
    public ServiceCenterTimeScheduleDTO getServiceCenterTimeScheduleById(@RequestParam(value = "serviceCenterTimeScheduleId") int serviceCenterTimeScheduleId){
        return serviceCenterTimeScheduleService.getServiceCenterTimeScheduleById(serviceCenterTimeScheduleId);
    }

    @GetMapping(
            path = {"/getAllServiceCenterTimeSchedules"}
    )
    public List<ServiceCenterTimeScheduleDTO> getAllServiceCenterTimeSchedules(){
        List<ServiceCenterTimeScheduleDTO> serviceCenterDateScheduleDTOS = serviceCenterTimeScheduleService.getAllServiceCenterTimeSchedules();
        return serviceCenterDateScheduleDTOS;
    }

    @PutMapping(
            path = {"/deActivateServiceCenterTimeSchedule/{id}"}
    )
    public String deActivateServiceCenterTimeSchedule(@PathVariable (value = "id") int id){
        return serviceCenterTimeScheduleService.deActivateServiceCenterTimeSchedule(id);
    }

    @DeleteMapping(
            path = {"/deleteServiceCenterTimeSchedule/{id}"}
    )
    public String deleteServiceCenterTimeSchedule(@PathVariable (value = "id") int id){
        return serviceCenterTimeScheduleService.deleteServiceCenterTimeSchedule(id);
    }

    @GetMapping(
            path = {"/getAllServiceCenterTimeSchedulesByActiveStatus/{id}"}
    )
    public List<ServiceCenterTimeScheduleDTO> getAllServiceCenterTimeSchedulesByActiveStatus(@PathVariable (value = "id") int id){
        List<ServiceCenterTimeScheduleDTO> serviceCenterTimeScheduleDTOS = serviceCenterTimeScheduleService.getAllServiceCenterTimeSchedulesByActiveStatus(id);
        return serviceCenterTimeScheduleDTOS;
    }
}
