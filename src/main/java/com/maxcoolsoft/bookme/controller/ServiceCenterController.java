package com.maxcoolsoft.bookme.controller;

import com.maxcoolsoft.bookme.dto.ServiceCenterDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterUpdateDTO;
import com.maxcoolsoft.bookme.service.ServiceCenterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/service_center")
@CrossOrigin
public class ServiceCenterController {
    @Autowired
    private ServiceCenterService serviceCenterService;

    @PostMapping("/saveServiceCenter")
    public String saveServiceCenter(@RequestBody ServiceCenterDTO serviceCenterDTO){
       return serviceCenterService.saveServiceCenter(serviceCenterDTO);
    }

    @PutMapping("/updateServiceCenter")
    public String updateCenterService(@RequestBody ServiceCenterUpdateDTO serviceCenterUpdateDTO){
        return serviceCenterService.updateServiceCenter(serviceCenterUpdateDTO);
    }

    @GetMapping(path = "/get-by-id", params = "serviceCenterId")
    public ServiceCenterDTO getServiceCenterById(@RequestParam(value = "serviceCenterId") int serviceCenterId){
        return serviceCenterService.getServiceCenterById(serviceCenterId);
    }

    @GetMapping(
            path = {"/getAllServiceCenters"}
    )
    public List<ServiceCenterDTO> getAllServiceCenters(){
        List<ServiceCenterDTO> allServiceCenters = serviceCenterService.getAllServiceCenters();
        return allServiceCenters;
    }

    @DeleteMapping(
            path = {"/deleteServiceCenter/{id}"}
    )
    public String deleteServiceCenter(@PathVariable (value = "id") int id){
        return serviceCenterService.deleteServiceCenter(id);
    }

    @GetMapping(
            path = {"/getAllServiceCentersByActiveStatus/{id}"}
    )
    public List<ServiceCenterDTO> getAllServiceCentersByActiveStatus(@PathVariable (value = "id") int id){
        List<ServiceCenterDTO> serviceCenterDTOS = serviceCenterService.getAllServiceCentersByActiveStatus(id);
        return serviceCenterDTOS;
    }

    @PutMapping(
            path = {"/deActivateServiceCenter/{id}"}
    )
    public String deActivateServiceCenter(@PathVariable (value = "id") int id){
        return serviceCenterService.deActivateServiceCenter(id);
    }

}
