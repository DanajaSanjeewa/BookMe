package com.maxcoolsoft.bookme.controller;

import com.maxcoolsoft.bookme.dto.ServiceMasterDTO;
import com.maxcoolsoft.bookme.dto.ServiceMasterUpdateDTO;
import com.maxcoolsoft.bookme.service.ServiceMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/service_master_controller")
@CrossOrigin
public class ServiceMasterController {
    @Autowired
    private ServiceMasterService serviceMasterService;

    @PostMapping("/saveServiceMaster")
    public String saveServiceMaster(@RequestBody ServiceMasterDTO serviceMasterDTO){
        return serviceMasterService.saveServiceMaster(serviceMasterDTO);
    }

    @PutMapping("/updateServiceMaster")
    public String updateServiceMaster(@RequestBody ServiceMasterUpdateDTO serviceMasterUpdateDTO){
        return serviceMasterService.updateServiceMaster(serviceMasterUpdateDTO);
    }

    @GetMapping(path = "/get-by-id", params = "serviceMasterId")
    public ServiceMasterDTO getServiceMasterById(@RequestParam(value = "serviceMasterId") int serviceMasterId){
        return serviceMasterService.getServiceMasterById(serviceMasterId);
    }

    @GetMapping(
            path = {"/getAllServiceMasters"}
    )
    public List<ServiceMasterDTO> getAllServiceMasters(){
        List<ServiceMasterDTO> allServiceMasters = serviceMasterService.getAllServiceMasters();
        return allServiceMasters;
    }

    @DeleteMapping(
            path = {"/deleteServiceMaster/{id}"}
    )
    public String deleteServiceMaster(@PathVariable (value = "id") int id){
        return serviceMasterService.deleteServiceMaster(id);
    }

    @GetMapping(
            path = {"/getAllServiceMastersByActiveStatus/{id}"}
    )
    public List<ServiceMasterDTO> getAllServiceMastersByActiveStatus(@PathVariable (value = "id") int id){
        List<ServiceMasterDTO> serviceMasterDTOS = serviceMasterService.getAllServiceMastersByActiveStatus(id);
        return serviceMasterDTOS;
    }

    @PutMapping(
            path = {"/deActivateServiceMaster/{id}"}
    )
    public String deActivateServiceMaster(@PathVariable (value = "id") int id){
        return serviceMasterService.deActivateServiceMaster(id);
    }

}
