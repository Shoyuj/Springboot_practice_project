package com.escar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SpringBootApplication
@RestController
@RequestMapping("api/v1/customers")
public class Main {

    private final CustomerRepository customerRepository;

    public Main(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class,args);
    }

    @GetMapping
    public List<Customer> getCustomers(){
        return customerRepository.findAll();
    }

    record NewCustomer(String name,String email,Integer age){

    }

    @PostMapping
    public void addCustomer(@RequestBody NewCustomer response){
        Customer customer=new Customer();
        customer.setAge(response.age);
        customer.setEmail(response.email);
        customer.setName(response.name);
        customerRepository.save(customer);
    }

//    @DeleteMapping("{customerId}")
//    public void deleteCustomer(@PathVariable("customerId") Integer id){
//        customerRepository.deleteById(id);
//    }


//    record updateCustomer(String name,String email,Integer age){
//
//    }

    @PutMapping("{customerId}")
    public void updateCustomer(@PathVariable("customerId") Integer id,@RequestBody NewCustomer response){
        Customer customer = customerRepository.findById(id).orElseThrow();
        customer.setAge(response.age);
        customer.setEmail(response.email);
        customer.setName(response.name);
        customerRepository.save(customer);
    }
}
