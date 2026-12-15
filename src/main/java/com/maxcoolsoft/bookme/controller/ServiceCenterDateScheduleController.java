package com.maxcoolsoft.bookme.controller;

import com.maxcoolsoft.bookme.dto.ServiceCenterDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterDateScheduleDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterDateScheduleUpdateDTO;
import com.maxcoolsoft.bookme.service.ServiceCenterDateScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/v1/service_center_date_schedule")
@CrossOrigin
public class ServiceCenterDateScheduleController {
    @Autowired
    private ServiceCenterDateScheduleService serviceCenterDateScheduleService;

    @PostMapping("/saveServiceCenterDateSchedule")
    public String saveServiceCenterDateSchedule(@RequestBody ServiceCenterDateScheduleDTO serviceCenterDateScheduleDTO){
        return serviceCenterDateScheduleService.saveServiceCenterDateSchedule(serviceCenterDateScheduleDTO);
    }

    @PutMapping("/updateServiceCenterDateSchedule")
    public String updateServiceCenterDateSchedule(@RequestBody ServiceCenterDateScheduleUpdateDTO serviceCenterDateScheduleUpdateDTO){
        return serviceCenterDateScheduleService.updateServiceCenterDateSchedule(serviceCenterDateScheduleUpdateDTO);
    }

    @PutMapping(
            path = {"/deActivateServiceCenterDateSchedule/{id}"}
    )
    public String deActivateServiceCenterDateSchedule(@PathVariable (value = "id") int id){
        return serviceCenterDateScheduleService.deActivateServiceCenterDateSchedule(id);
    }

    @GetMapping(path = "/get-by-id", params = "serviceCenterDateScheduleId")
    public ServiceCenterDateScheduleDTO getServiceCenterDateScheduleById(@RequestParam(value = "serviceCenterDateScheduleId") int serviceCenterDateScheduleId){
        return serviceCenterDateScheduleService.getServiceCenterDateScheduleById(serviceCenterDateScheduleId);
    }

    @GetMapping(
            path = {"/getAllServiceCenterDateSchedules"}
    )
    public List<ServiceCenterDateScheduleDTO> getAllServiceCenterDateSchedules(){
        List<ServiceCenterDateScheduleDTO> serviceCenterDateScheduleDTOS = serviceCenterDateScheduleService.getAllServiceCenterDateSchedules();
        return serviceCenterDateScheduleDTOS;
    }

    @DeleteMapping(
            path = {"/deleteServiceCenterDateSchedule/{id}"}
    )
    public String deleteServiceCenterDateSchedule(@PathVariable (value = "id") int id){
        return serviceCenterDateScheduleService.deleteServiceCenterDateSchedule(id);
    }

    @GetMapping(
            path = {"/getAllServiceCenterDateSchedulesByActiveStatus/{id}"}
    )
    public List<ServiceCenterDateScheduleDTO> getAllServiceCenterDateSchedulesByActiveStatus(@PathVariable (value = "id") int id){
        List<ServiceCenterDateScheduleDTO> allServiceCenterDateSchedulesByActiveStatus = serviceCenterDateScheduleService.getAllServiceCenterDateSchedulesByActiveStatus(id);
        return allServiceCenterDateSchedulesByActiveStatus;
    }
}
