package model;
import java.util.ArrayList;
import java.util.List;
public class Order {
	
	    private int orderId;
	    private Customer customer;
	    private List<MenuItem> items = new ArrayList<>();

	    public Order(int orderId, Customer customer) {
	        this.orderId = orderId;
	        this.customer = customer;
	    }

	    public int getOrderId() { return orderId; }

	    public void addItem(MenuItem item) { items.add(item); }

	    @Override
	    public String toString() {
	        return "Order{orderId=" + orderId + ", customer=" + customer +
	                ", items=" + items + "}";
	    }
	}


