package ra.k24.javaweb.hackathon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.k24.javaweb.hackathon.model.entity.Customer;
import ra.k24.javaweb.hackathon.service.CustomerService;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping
    public String listCustomer(Model model){
        model.addAttribute("list",customerService.getCustomers());
        return "listCustomers";
    }

    @GetMapping("/insertCustomer")
    public String insertCustomer(Model model){
        model.addAttribute("c",new Customer());
        return "insertCustomer";
    }

    @PostMapping("/insertCustomer")
    public String insertCustomerProcess(@ModelAttribute("c")Customer c, Model model){
        Customer customer = customerService.insertCustomer(c);
        if(customer!=null){
            return "redirect:/customers";
        }
        model.addAttribute("error","Thêm mới khách hàng thất bại!");
        model.addAttribute("c",c);
        return "insertCustomer";
    }
}
