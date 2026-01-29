/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

public class Product {
  
   protected String name;
   private double price;
   private int quantity;
   protected double discount;
   
   public Product(){
       this.name = " ";
       this.price = 0;
      
   }
   
   public Product(String name, double price){
       this.name= name;
       this.price = price;
   
   }
   
    public String getName(){
       return name;
   }
    
    public double getPrice(){
       return price;
   }
    
    public int getQuantity(){
       return quantity;
   }
    
    public void setName(String name){
       this.name = name;
   }
    public void setQuantity(int qty){
       this.quantity = qty;
   }
   
    public void setPrice(double price){
        this.price = price;
}
   
   

}
