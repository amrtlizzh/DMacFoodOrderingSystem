/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.util.ArrayList;

public class OrderMenu {

        public static ArrayList<Product> getItems(){
        ArrayList<Product> menuItems = new ArrayList<>();

        menuItems.add(new mainDish("DMac Samako Burger", 4.50));
        menuItems.add(new mainDish("DMac Beef Burger", 6.00));
        menuItems.add(new mainDish("Fried Chicken", 4.00));
        menuItems.add(new mainDish("French Fries", 3.00));
        menuItems.add(new mainDish("DMac Chicky Burger", 5.50));
        menuItems.add(new Dessert("Ice Cream Oreo", 3.50));
        menuItems.add(new Dessert("Apple Pie", 2.00));
        menuItems.add(new Dessert("Coke", 4));
        menuItems.add(new Beverages("Ice Lemon Tea", 3.80));
        menuItems.add(new Beverages("Milo", 3.00));

        return menuItems;
    }

}
