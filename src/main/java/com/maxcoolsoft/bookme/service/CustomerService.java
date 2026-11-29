package com.maxcoolsoft.bookme.service;

import com.maxcoolsoft.bookme.dto.CustomerDTO;
import com.maxcoolsoft.bookme.dto.CustomerUpdateDTO;
import com.maxcoolsoft.bookme.entity.Customer;
import com.maxcoolsoft.bookme.repo.CustomerRepo;
import com.maxcoolsoft.bookme.service.impl.CustomerServiceInterface;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService implements CustomerServiceInterface {
    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public String saveCustomer(CustomerDTO customerDTO) {
        System.out.println(customerDTO.getCustomerName());

//        Customer customer = new Customer();
//        customer.setCustomerId(customerDTO.getCustomerId());
//        customer.setCustomerName(customerDTO.getCustomerName());
//        customer.setCustomerAddress(customerDTO.getCustomerAddress());
//        customer.setContactNumber(customerDTO.getContactNumber());
//        customer.setIsActive(customerDTO.getIsActive());

        Customer customer = modelMapper.map(customerDTO, Customer.class);
        customerRepo.save(customer);
        return "Customer Saved";
    }

    @Override
    public String updateCustomer(CustomerUpdateDTO customerDTO) {
        if(customerRepo.existsById(customerDTO.getCustomerId())){
            Customer customer = customerRepo.getReferenceById(customerDTO.getCustomerId());
            customer.setCustomerAddress(customerDTO.getCustomerAddress());
            customer.setCustomerEmail(customerDTO.getCustomerEmail());
            customer.setContactNumber(customerDTO.getContactNumber());
            customer.setCustomerLocation(customerDTO.getCustomerLocation());

            customerRepo.save(customer);
            return "Customer Updated";
        }else{
            throw new RuntimeException("Update Fail.");
        }
    }

    @Override
    public String deActivateCustomer(int customerId) {
        if(customerRepo.existsById(customerId)){
            Customer customer = customerRepo.getReferenceById(customerId);
            customer.setIsActive(0);

            customerRepo.save(customer);
            return "Customer De-Activated";
        }else{
            throw new RuntimeException("Customer not found.");
        }
    }

    @Override
    public CustomerDTO getCustomerById(int customerId) {
        if(customerRepo.existsById(customerId)){
            Customer customer = customerRepo.getReferenceById(customerId);

//            CustomerDTO customerDTO = new CustomerDTO();
//            customerDTO.setCustomerId(customer.getCustomerId());
//            customerDTO.setCustomerName(customer.getCustomerName());
//            customerDTO.setCustomerAddress(customer.getCustomerAddress());
//            customerDTO.setContactNumber(customer.getContactNumber());
//            customerDTO.setIsActive(customer.getIsActive());

            CustomerDTO customerDTO = modelMapper.map(customer, CustomerDTO.class);

            return customerDTO;

//            if we try return in single line code
//            return modelMapper.map(customerRepo.getReferenceById(customerId), CustomerDTO.class);
        }else{
            throw new RuntimeException("Customer not found.");
        }
    }

    public List<CustomerDTO> getAllCustomers() {
        List<Customer> allCustomers = customerRepo.findAll();
//        List<CustomerDTO> customerDTOS = new ArrayList<>();
//        for(Customer customer : allCustomers) {
//
//            CustomerDTO customerDTO = new CustomerDTO();
//            customerDTO.setCustomerId(customer.getCustomerId());
//            customerDTO.setCustomerName(customer.getCustomerName());
//            customerDTO.setCustomerAddress(customer.getCustomerAddress());
//            customerDTO.setContactNumber(customeretIsActive());
//
//            customerDTOS.add(customerDTO).getContactNumber());
////            customerDTO.setIsActive(customer.g;
//        }
        List<CustomerDTO> customerDTOS = modelMapper.map(allCustomers, new TypeToken<List<CustomerDTO>>(){}.getType());
        return customerDTOS;
    }

    @Override
    public String deleteCustomer(int id) {
        if(customerRepo.existsById(id)){
            customerRepo.deleteById(id);
            return id+" Customer deleted";
        }else{
            throw new RuntimeException("Customer not found.");
        }
    }

    @Override
    public List<CustomerDTO> getAllCustomersByActiveStatus(int id) {
        List<Customer> allCustomers = customerRepo.findAllByIsActiveEquals(id);
//        List<CustomerDTO> customerDTOS = new ArrayList<>();
//        for(Customer customer : allCustomers) {
//
//            CustomerDTO customerDTO = new CustomerDTO();
//            customerDTO.setCustomerId(customer.getCustomerId());
//            customerDTO.setCustomerName(customer.getCustomerName());
//            customerDTO.setCustomerAddress(customer.getCustomerAddress());
//            customerDTO.setContactNumber(customer.getContactNumber());
//            customerDTO.setIsActive(customer.getIsActive());
//
//            customerDTOS.add(customerDTO);
//        }
        List<CustomerDTO> customerDTOS = modelMapper.map(allCustomers, new TypeToken<List<CustomerDTO>>(){}.getType());
        return customerDTOS;
    }
}
