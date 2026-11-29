package com.maxcoolsoft.bookme.controller;

import com.maxcoolsoft.bookme.dto.CustomerDTO;
import com.maxcoolsoft.bookme.dto.CustomerUpdateDTO;
import com.maxcoolsoft.bookme.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/customer")
@CrossOrigin
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping("/saveCustomer")
    public String saveCustomer(@RequestBody CustomerDTO customerDTO){
       return customerService.saveCustomer(customerDTO);
    }

    @PutMapping("/updateCustomer")
    public String updateCustomer(@RequestBody CustomerUpdateDTO customerDTO){
        return customerService.updateCustomer(customerDTO);
    }

    @PutMapping(
            path = {"/deActivateCustomer/{id}"}
    )
    public String deActivateCustomer(@PathVariable (value = "id") int id){
        return customerService.deActivateCustomer(id);
    }

    @GetMapping(path = "/get-by-id", params = "customerId")
    public CustomerDTO getCustomerById(@RequestParam(value = "customerId") int customerId){
        return customerService.getCustomerById(customerId);
    }

    @GetMapping(
            path = {"/getAllCustomers"}
    )
    public List<CustomerDTO> getAllCustomers(){
        List<CustomerDTO> customerDTOS = customerService.getAllCustomers();
        return customerDTOS;
    }

    @DeleteMapping(
            path = {"/deleteCustomer/{id}"}
    )
    public String deleteCustomer(@PathVariable (value = "id") int id){
        return customerService.deleteCustomer(id);
    }

    @GetMapping(
            path = {"/getAllCustomersByActiveStatus/{id}"}
    )
    public List<CustomerDTO> getAllCustomersByActiveStatus(@PathVariable (value = "id") int id){
        List<CustomerDTO> customerDTOS = customerService.getAllCustomersByActiveStatus(id);
        return customerDTOS;
    }

}
