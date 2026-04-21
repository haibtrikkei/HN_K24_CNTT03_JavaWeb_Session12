package ra.k24.javaweb.hackathon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.k24.javaweb.hackathon.model.entity.Customer;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findCustomersByCusNameContaining(String cusName);

    List<Customer> findCustomerByCusId(Long cusId);
}
