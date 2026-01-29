/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

    public class Customer {
        private String name;
        private String username;
        private String password;
    
    public Customer(String name, String username, String password) {
        this.name = name;
        this.username = username;
        this.password = password;
    }
    
    public void setName(String text) {
        this.name = name;
    }
    
    public void setUsername(String text) {
        this.username = username;
    }
    
    public void setPassword(String text) {
        this.password = password;
    }
    
    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}

