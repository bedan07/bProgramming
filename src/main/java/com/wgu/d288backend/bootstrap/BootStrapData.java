package com.wgu.d288backend.bootstrap;

import com.wgu.d288backend.dao.CustomerRepository;
import com.wgu.d288backend.dao.DivisionRepository;
import com.wgu.d288backend.entities.Customer;
import com.wgu.d288backend.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // The guide suggests running this only if the database is mostly empty.
        // Since you have 1 manual customer, we check if count is less than 5.
        if (customerRepository.count() < 5) {

            // We need a division (state) to assign to these customers.
            // This grabs the first one available in your database.
            Division division = divisionRepository.findAll().stream().findFirst().orElse(null);

            if (division != null) {
                String[] names = {"Alice", "Bob", "Charlie", "Diana", "Evan"};

                for (String name : names) {
                    Customer c = new Customer();
                    c.setFirstName(name);
                    c.setLastName("Sample");
                    c.setAddress("123 Test St");
                    c.setPostal_code("12345");
                    c.setPhone("(555) 555-5555");
                    c.setDivision(division);
                    customerRepository.save(c);
                }

                System.out.println("Sample customers added!");
            }
        }
    }
}