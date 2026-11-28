package com.maxcoolsoft.bookme.controller;

import com.maxcoolsoft.bookme.dto.BarberServiceSlotDTO;
import com.maxcoolsoft.bookme.dto.BarberServiceSlotUpdateDTO;
import com.maxcoolsoft.bookme.service.BarberServiceSlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/barber_service_slot")
@CrossOrigin
public class BarberServiceSlotController {
    @Autowired
    private BarberServiceSlotService barberServiceSlot;
    @PostMapping("/saveBarberServiceSlot")
    public String saveBarberServiceSlot(@RequestBody BarberServiceSlotDTO barberServiceSlotDTO){
        return barberServiceSlot.saveBarberServiceSlot(barberServiceSlotDTO);
    }

    @PutMapping("/updateBarberServiceSlot")
    public String updateBarberServiceSlot(@RequestBody BarberServiceSlotUpdateDTO barberServiceSlotDTO){
        return barberServiceSlot.updateBarberServiceSlot(barberServiceSlotDTO);
    }

    @GetMapping(path = "/get-by-id", params = "barberId")
    public BarberServiceSlotDTO getBarberServiceSlotById(@RequestParam(value = "barberServiceSlotId") int barberServiceSlotId){
        return barberServiceSlot.getBarberServiceSlotById(barberServiceSlotId);
    }

    @GetMapping(
            path = {"/getAllBarberServiceSlots"}
    )
    public List<BarberServiceSlotDTO> getAllBarberServiceSlots(){
        List<BarberServiceSlotDTO> barberServiceSlotDTOS = barberServiceSlot.getAllBarberServiceSlots();
        return barberServiceSlotDTOS;
    }

    @DeleteMapping(
            path = {"/deleteBarberServiceSlot/{id}"}
    )
    public String deleteBarberServiceSlot(@PathVariable (value = "id") int id){
        return barberServiceSlot.deleteBarberServiceSlot(id);
    }

    @GetMapping(
            path = {"/getAllBarberServiceSlotsByActiveStatus/{id}"}
    )
    public List<BarberServiceSlotDTO> getAllBarberServiceSlotsByActiveStatus(@PathVariable (value = "id") int id){
        List<BarberServiceSlotDTO> barberServiceSlotDTOS = barberServiceSlot.getAllBarberServiceSlotsByActiveStatus(id);
        return barberServiceSlotDTOS;
    }
}
