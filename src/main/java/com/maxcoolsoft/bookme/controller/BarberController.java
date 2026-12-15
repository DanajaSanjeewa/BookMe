package com.maxcoolsoft.bookme.controller;

import com.maxcoolsoft.bookme.dto.BarberDTO;
import com.maxcoolsoft.bookme.dto.BarberUpdateDTO;
import com.maxcoolsoft.bookme.service.BarberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/v1/barber")
@CrossOrigin
public class BarberController {
    @Autowired
    private BarberService barberService;

    @PostMapping("/saveBarber")
    public String saveBarber(@RequestBody BarberDTO barberDTO){
       return barberService.saveBarber(barberDTO);
    }

    @PutMapping("/updateBarber")
    public String updateBarber(@RequestBody BarberUpdateDTO barberDTO){
        return barberService.updateBarber(barberDTO);
    }

    @PutMapping(
            path = {"/deActivateBarber/{id}"}
    )
    public String deActivateBarber(@PathVariable (value = "id") int id){
        return barberService.deActivateBarber(id);
    }

    @GetMapping(path = "/get-by-id", params = "barberId")
    public BarberDTO getBarberById(@RequestParam(value = "barberId") int barberId){
        return barberService.getBarberById(barberId);
    }

    @GetMapping(
            path = {"/getAllBarbers"}
    )
    public List<BarberDTO> getAllBarbers(){
        List<BarberDTO> barberDTOS = barberService.getAllBarbers();
        return barberDTOS;
    }

    @DeleteMapping(
            path = {"/deleteBarber/{id}"}
    )
    public String deleteBarber(@PathVariable (value = "id") int id){
        return barberService.deleteBarber(id);
    }

    @GetMapping(
            path = {"/getAllBarbersByActiveStatus/{id}"}
    )
    public List<BarberDTO> getAllBarbersByActiveStatus(@PathVariable (value = "id") int id){
        List<BarberDTO> barberDTOS = barberService.getAllBarbersByActiveStatus(id);
        return barberDTOS;
    }

}
