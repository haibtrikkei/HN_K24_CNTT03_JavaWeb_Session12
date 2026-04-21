package ra.k24.javaweb.hackathon.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.k24.javaweb.hackathon.model.entity.Customer;
import ra.k24.javaweb.hackathon.repository.CustomerRepository;
import ra.k24.javaweb.hackathon.service.CustomerService;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public List<Customer> getCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer insertCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> findCustomersByName(String cusName) {
        return customerRepository.findCustomersByCusNameContaining(cusName);
    }

    @Override
    public boolean deleteCustomer(Long cusId) {
        //Tìm xem có tồn tại cusId hay không?
        Optional<Customer> customer = customerRepository.findById(cusId);
        if(customer.isPresent()){
            customerRepository.deleteById(cusId);
            return true;
        }
        return false;
    }
}
