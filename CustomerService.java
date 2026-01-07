package service;
import model.Customer;
import java.util.*;
public class CustomerService {	
	    private List<Customer> customers = new ArrayList<>();

	    public void add(Customer customer) { customers.add(customer); }

	    public Customer getById(int id) {
	        return customers.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
	    }

	    public void view() {
	        if(customers.isEmpty()) System.out.println("⚠ No customers found.");
	        else {
	            System.out.println("\n--- CUSTOMERS ---");
	            customers.forEach(System.out::println);
	        }
	    }
	
	}


