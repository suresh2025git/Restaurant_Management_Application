package service;
import model.*;
import exception.*;
import java.util.*;

public class OrderService {
	    private List<Order> orders = new ArrayList<>();
	    private CustomerService customerService;

	    public OrderService(CustomerService customerService) {
	        this.customerService = customerService;
	    }

	    public Order create(int orderId, int customerId) {
	        Customer customer = customerService.getById(customerId);
	        if (customer == null) throw new RuntimeException("Customer not found");
	        Order order = new Order(orderId, customer);
	        orders.add(order);
	        return order;
	    }

	    public Order getById(int orderId) {
	        return orders.stream().filter(o -> o.getOrderId() == orderId).findFirst().orElse(null);
	    }

	    public void addItem(int orderId, MenuItem item) {
	        Order order = getById(orderId);
	        if(order == null) throw new RuntimeException("Order not found");
	        order.addItem(item);
	    }

	    public void view() {
	        if(orders.isEmpty()) System.out.println("⚠ No orders found.");
	        else {
	            System.out.println("\n--- ORDERS ---");
	            orders.forEach(System.out::println);
	        }
	    }
}
