package com.maxcoolsoft.bookme.service.impl;

import com.maxcoolsoft.bookme.dto.CustomerDTO;
import com.maxcoolsoft.bookme.dto.CustomerUpdateDTO;

import java.util.List;

public interface CustomerServiceInterface {
    String saveCustomer(CustomerDTO customerDTO);

    String updateCustomer(CustomerUpdateDTO customerUpdateDTO);

    String deActivateCustomer(int customerId);

    CustomerDTO getCustomerById(int customerId);

    List<CustomerDTO> getAllCustomers();

    String deleteCustomer(int id);

    List<CustomerDTO> getAllCustomersByActiveStatus(int id);
}
