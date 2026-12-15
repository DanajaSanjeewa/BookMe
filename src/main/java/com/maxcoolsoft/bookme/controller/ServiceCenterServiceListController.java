package com.maxcoolsoft.bookme.controller;

import com.maxcoolsoft.bookme.dto.ServiceCenterServiceListDTO;
import com.maxcoolsoft.bookme.dto.ServiceCenterServiceListUpdateDTO;
import com.maxcoolsoft.bookme.service.ServiceCenterServiceListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/service_center_service_list_controller")
@CrossOrigin
public class ServiceCenterServiceListController {
    @Autowired
    private ServiceCenterServiceListService serviceCenterServiceListService;

    @PostMapping("/saveServiceCenterServiceList")
    public String saveServiceCenterServiceList(@RequestBody ServiceCenterServiceListDTO serviceCenterServiceListDTO){
        return serviceCenterServiceListService.saveServiceCenterServiceList(serviceCenterServiceListDTO);
    }

    @PutMapping("/updateServiceCenterServiceList")
    public String updateServiceCenterServiceList(@RequestBody ServiceCenterServiceListUpdateDTO serviceCenterServiceListUpdateDTO){
        return serviceCenterServiceListService.updateServiceCenterServiceList(serviceCenterServiceListUpdateDTO);
    }

    @GetMapping(path = "/get-by-id", params = "serviceCenterServiceListId")
    public ServiceCenterServiceListDTO getServiceCenterServiceListById(@RequestParam(value = "serviceCenterServiceListId") int serviceCenterServiceListId){
        return serviceCenterServiceListService.getServiceCenterServiceListById(serviceCenterServiceListId);
    }

    @GetMapping(
            path = {"/getAllServiceCenterServiceLists"}
    )
    public List<ServiceCenterServiceListDTO> getAllServiceCenterServiceLists(){
        List<ServiceCenterServiceListDTO> allServiceCenterServiceLists = serviceCenterServiceListService.getAllServiceCenterServiceLists();
        return allServiceCenterServiceLists;
    }

    @DeleteMapping(
            path = {"/deleteServiceCenterServiceList/{id}"}
    )
    public String deleteServiceCenterServiceList(@PathVariable (value = "id") int id){
        return serviceCenterServiceListService.deleteServiceCenterServiceList(id);
    }

    @GetMapping(
            path = {"/getAllServiceCenterServiceListsByActiveStatus/{id}"}
    )
    public List<ServiceCenterServiceListDTO> getAllServiceCenterServiceListsByActiveStatus(@PathVariable (value = "id") int id){
        List<ServiceCenterServiceListDTO> serviceCenterServiceListDTOS = serviceCenterServiceListService.getAllServiceCenterServiceListsByActiveStatus(id);
        return serviceCenterServiceListDTOS;
    }

    @PutMapping(
            path = {"/deActivateServiceCenterServiceList/{id}"}
    )
    public String deActivateServiceCenterServiceList(@PathVariable (value = "id") int id){
        return serviceCenterServiceListService.deActivateServiceCenterServiceList(id);
    }

}
