package model;

public class MenuItem {
	    private int id;
	    private String name;
	    private double price;
	    private String category;

	    public MenuItem(int id, String name, double price, String category) {
	        this.id = id;
	        this.name = name;
	        this.price = price;
	        this.category = category;
	    }

	    public int getId() { return id; }

	    @Override
	    public String toString() {
	        return "MenuItem{id=" + id + ", name='" + name + '\'' +
	                ", price=" + price + ", category='" + category + "'}";
	    }
	}



