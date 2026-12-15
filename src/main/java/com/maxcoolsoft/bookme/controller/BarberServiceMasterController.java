package com.maxcoolsoft.bookme.controller;

import com.maxcoolsoft.bookme.dto.BarberServiceMasterDTO;
import com.maxcoolsoft.bookme.dto.BarberServiceMasterUpdateDTO;
import com.maxcoolsoft.bookme.service.BarberServiceMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/barber_service_master_controller")
@CrossOrigin
public class BarberServiceMasterController {
    @Autowired
    private BarberServiceMasterService barberServiceMasterService;

    @PostMapping("/saveBarberServiceMaster")
    public String saveBarberServiceMaster(@RequestBody BarberServiceMasterDTO barberServiceMasterDTO){
        return barberServiceMasterService.saveBarberServiceMaster(barberServiceMasterDTO);
    }

    @PutMapping("/updateBarberServiceMaster")
    public String updateBarberServiceMaster(@RequestBody BarberServiceMasterUpdateDTO barberServiceMasterUpdateDTO){
        return barberServiceMasterService.updateBarberServiceMaster(barberServiceMasterUpdateDTO);
    }

    @GetMapping(path = "/get-by-id", params = "barberServiceMasterId")
    public BarberServiceMasterDTO getBarberServiceMasterById(@RequestParam(value = "barberServiceMasterId") int barberServiceMasterId){
        return barberServiceMasterService.getBarberServiceMasterById(barberServiceMasterId);
    }

    @GetMapping(
            path = {"/getAllBarberServiceMasters"}
    )
    public List<BarberServiceMasterDTO> getAllBarberServiceMasters(){
        List<BarberServiceMasterDTO> allBarberServiceMasters = barberServiceMasterService.getAllBarberServiceMasters();
        return allBarberServiceMasters;
    }

    @DeleteMapping(
            path = {"/deleteBarberServiceMaster/{id}"}
    )
    public String deleteBarberServiceMaster(@PathVariable (value = "id") int id){
        return barberServiceMasterService.deleteBarberServiceMaster(id);
    }

    @GetMapping(
            path = {"/getAllBarberServiceMastersByActiveStatus/{id}"}
    )
    public List<BarberServiceMasterDTO> getAllBarberServiceMastersByActiveStatus(@PathVariable (value = "id") int id){
        List<BarberServiceMasterDTO> barberServiceMasterDTOS = barberServiceMasterService.getAllBarberServiceMastersByActiveStatus(id);
        return barberServiceMasterDTOS;
    }

    @PutMapping(
            path = {"/deActivateBarberServiceMaster/{id}"}
    )
    public String deActivateBarberServiceMaster(@PathVariable (value = "id") int id){
        return barberServiceMasterService.deActivateBarberServiceMaster(id);
    }

}
