package com.example.d288;

import javax.sql.DataSource;
import com.example.d288.dao.CustomerRepository;
import com.example.d288.dao.DivisionRepository;
import com.example.d288.entities.Customer;
import com.example.d288.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Optional;

@SpringBootApplication
public class D288Application {

    public static void main(String[] args) {
        SpringApplication.run(D288Application.class, args);
    }

    @Bean
    CommandLineRunner loadData(CustomerRepository customerRepository,
                               DivisionRepository divisionRepository,
                               DataSource dataSource) {

        return args -> {
            System.out.println(">>> DB URL = " + dataSource.getConnection().getMetaData().getURL());
            System.out.println(">>> Customer count at startup = " + customerRepository.count());
            System.out.println(">>> Test customer exists? " +
                    customerRepository.existsByFirstNameAndLastName("TestFirst1","TestLast1"));

            if (customerRepository.count() >= 5) {
                return;
            }

            Optional<Division> divisionOptional = divisionRepository.findById(2L);
            if (divisionOptional.isEmpty()) {
                return;
            }

            Division division = divisionOptional.get();

            for (int i = 1; i <= 5; i++) {

                Customer customer = new Customer();
                customer.setFirstName("TestFirst" + i);
                customer.setLastName("TestLast" + i);
                customer.setAddress("123 Test Street");
                customer.setPostalCode("12345");
                customer.setPhone("555-000" + i);
                customer.setDivision(division);

                customerRepository.save(customer);
            }
        };
    }
}