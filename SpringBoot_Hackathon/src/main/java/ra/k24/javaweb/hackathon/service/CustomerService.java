package ra.k24.javaweb.hackathon.service;

import ra.k24.javaweb.hackathon.model.entity.Customer;

import java.util.List;

public interface CustomerService {
    List<Customer> getCustomers();
    Customer insertCustomer(Customer customer);
    Customer updateCustomer(Customer customer);
    List<Customer> findCustomersByName(String cusName);
    boolean deleteCustomer(Long cusId);
}
