package service;

import model.MenuItem;

import java.util.*;
public class MenuService {

	    private List<MenuItem> menuItems = new ArrayList<>();

	    public void add(MenuItem item) { menuItems.add(item); }

	    public MenuItem getById(int id) {
	        return menuItems.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
	    }

	    public void view() {
	        if(menuItems.isEmpty()) System.out.println("⚠ No menu items found.");
	        else {
	            System.out.println("\n--- MENU ITEMS ---");
	            menuItems.forEach(System.out::println);
	        }
	    }
	}


