
package project;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.image.Image ;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;

public class FoodOrderingSystem extends Application{
    
    //double totalFinal;
    private ArrayList<Product> menuItems = new ArrayList<>();
    
    @Override
    public void start(Stage primaryStage) {
        ImageView imageView = new ImageView();
        imageView.setFitWidth(500);
        imageView.setFitHeight(300);
        
        Image img = new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\TutorialOOPSEM2\\cover.png");
        imageView.setImage(img);
        
        Label labelName = new Label();
    	labelName.setFont(Font.font("Brush Script MT", 50));
    	labelName.setText("Welcome to DMac Fast Food Restaurant");
    	
        
        Button start=new Button("Start order now !");
        start.setOnAction(e ->{        
        ShowMenu(primaryStage);
    });
        
        VBox box= new VBox(70);
        box.getChildren().addAll(imageView, labelName, start);
        box.setAlignment(Pos.CENTER);
        box.setBackground(Background.fill(Color.BLANCHEDALMOND));
    
    Scene root = new Scene(box, 800, 700);
        primaryStage.setTitle("Hello Dear! ");
        primaryStage.setScene(root);
        primaryStage.show();
    }
    
 
    private void ShowMenu(Stage primaryStage) {
       
        GridPane grid=new GridPane();
        
        int col=0;
        int row=0;
        for (Product item : OrderMenu.getItems()) {
            
            Label nameLabel=new Label(item.getName());
            nameLabel.setPrefWidth(110);
            nameLabel.setAlignment(Pos.CENTER);
            Label priceLabel=new Label("RM"+String.valueOf(String.format("%.2f",item.getPrice())));
            priceLabel.setPrefWidth(100);
            priceLabel.setAlignment(Pos.CENTER);
            
            ImageView imageView = new ImageView();
            imageView.setFitWidth(100);
            imageView.setFitHeight(100);
            
            switch(item.getName()){
                case "DMac Samako Burger" :
                    Image img1 = new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\OOPJavaFx\\fish.png");
                    imageView.setImage(img1);
                        break;
                case "DMac Beef Burger" :
                    Image img2 = new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\OOPJavaFx\\beef.png");
                    imageView.setImage(img2);
                        break;
                case "Fried Chicken" :
                    Image img3 = new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\OOPJavaFx\\chicken.png");
                    imageView.setImage(img3);
                        break;
                case "French Fries"  :
                    Image img4 = new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\OOPJavaFx\\fries.png");
                    imageView.setImage(img4);
                        break;
                case "DMac Chicky Burger" : 
                    Image img5= new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\OOPJavaFx\\chickenBurger.png");
                    imageView.setImage(img5);
                        break;
                case "Ice Cream Oreo" :
                    Image img6= new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\OOPJavaFx\\oreo.png");
                    imageView.setImage(img6);
                        break;
                case "Apple Pie" :
                    Image img7= new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\OOPJavaFx\\pie.png");
                    imageView.setImage(img7);
                        break;
                case "Coke" : 
                    Image img8= new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\OOPJavaFx\\coke.png");
                    imageView.setImage(img8);
                        break;
                case "Ice Lemon Tea" :
                    Image img9= new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\OOPJavaFx\\tea.png");
                    imageView.setImage(img9);
                        break;
                case "Milo" :
                    Image img10= new Image("C:\\Users\\HP\\OneDrive\\Documents\\NetBeansProjects\\OOPJavaFx\\milo.png");
                    imageView.setImage(img10);
                        break;
            }
           
            VBox vbox= new VBox(7);
            vbox.getChildren().addAll(imageView, nameLabel, priceLabel);
            vbox.setAlignment(Pos.CENTER);
            
            
            Button addButton = new Button("+");
            Button removeButton = new Button("-");
            addButton.setPrefWidth(30);
            removeButton.setPrefWidth(30);
            
            TextField quantityField = new TextField();
            quantityField.setText("0");
            quantityField.setPrefWidth(30);
            quantityField.setEditable(false);

            addButton.setOnAction(e -> {
                int quantity = Integer.parseInt(quantityField.getText());
                quantityField.setText(String.valueOf(quantity + 1));
                item.setQuantity(Integer.parseInt(quantityField.getText()));
                menuItems.add(item);
            });
             
             
            removeButton.setOnAction(e -> {
                int quantity = Integer.parseInt(quantityField.getText());
                quantityField.setText(String.valueOf(Math.max(quantity-1, 0)));
                item.setQuantity(quantity-1);
                menuItems.remove(item);
                //showTotalRemove(item.getName());
            
            });
          
            HBox hbox = new HBox(4);
            hbox.getChildren().addAll(addButton, quantityField,removeButton);
            hbox.setAlignment(Pos.CENTER);
            
            VBox main= new VBox(9);
            main.getChildren().addAll(vbox, hbox);
            //main.setAlignment(Pos.CENTER);
           
            if(row==4){
                col++;
                row=0;
            }
            grid.add(main , row, col);  
            grid.setAlignment(Pos.CENTER); 
            grid.setHgap(30);
            grid.setVgap(30);
            row++;
                
        }
        /*Label totalLabel=new Label("Total Order:");
        totalLabel.setPrefWidth(110);
        totalLabel.setAlignment(Pos.CENTER);
            
        TextField showTotal = new TextField();
        showTotal.setMaxWidth(150);
        showTotal.setEditable(false);
        //showTotal.setText(String.valueOf(totalFinal));
            
        HBox totals=new HBox();
        totals.getChildren().addAll(totalLabel, showTotal);
        totals.setAlignment(Pos.CENTER);*/
          
        Button checkout = new Button();
        checkout.setText("Checkout");
        checkout.setPrefWidth(130);
        checkout.setOnAction(e -> Login());
        
        VBox vbox = new VBox(30);
        vbox.getChildren().addAll(grid, checkout);
        vbox.setBackground(Background.fill(Color.BURLYWOOD));
        vbox.setAlignment(Pos.CENTER);
 
        Scene root = new Scene(vbox, 800, 800);
        grid.setBackground(Background.fill(Color.BURLYWOOD));
        primaryStage.setTitle("DMac Fast Food Restaurant");
        primaryStage.setScene(root);
        primaryStage.show();
    }
 /*private double showTotalAdd(String name) {
        double total;
        Product products=new Product();
        
            if(name.equals(products.getName())){
            total=products.getPrice();
            totalFinal+=total;
 }

        return totalFinal;
 }
 private double showTotalRemove(String name) {
        double total;
        Product products=new Product();
        
            if(name.equals(products.getName())){
            total=products.getPrice();
            totalFinal-=total;
            }
                
        return totalFinal;
 }*/
 public void Login(){
    Stage startScreenStage = new Stage();
        Label nameLabel = new Label("Name:");
        Label usernLabel = new Label("UserName:");
        Label pass = new Label ("Password:");
        Label test = new Label ("                 ");
     
        
        TextField name = new TextField();
        nameLabel.setPrefWidth(100);
        name.setPromptText("Enter your name");
        name.setAlignment(Pos.BASELINE_LEFT);
        
        TextField usern = new TextField();
        usernLabel.setPrefWidth(100);
        usern.setPromptText("Enter your username");
        usern.setAlignment(Pos.BASELINE_LEFT);
        
        //TextField password = new TextField();
        PasswordField password = new PasswordField();
        pass.setPrefWidth(100);
       password.setPromptText("Enter password");
        password.setAlignment(Pos.BASELINE_LEFT);
        
        Customer u = new Customer(name.getText(), usern.getText(), password.getText());
        Button login = new Button();
        login.setText("  Login ");
       login.setOnAction(e -> {
                String enteredName = name.getText();
                String enteredUsername = usern.getText();
                String enteredPassword = password.getText();
                

                 boolean isLoginValid = false;

                try (BufferedReader reader = new BufferedReader(new FileReader("LoginInfo.txt"))) {
                    String line;
                   
                    while ((line = reader.readLine()) != null) {
                        String storedName = line;
                        String storedUsername = reader.readLine();
                        String storedPassword = reader.readLine();
                       
                         reader.readLine();
                          // Check if the entered credentials match any stored credentials
                       if (enteredName.equalsIgnoreCase(storedName)
                        && enteredUsername.equalsIgnoreCase(storedUsername)
                        && enteredPassword.equalsIgnoreCase(storedPassword)) {
                    isLoginValid= true;
                    startScreenStage.close();
                        break;
                    
                        }
                    }
                } catch (IOException ie) {
                }

               if (isLoginValid) {
                    displayOrderReceipt(name.getText());
                }else{
                    if(name.getText().length()== 0 || usern.getText().length() == 0 || password.getText().length()==0){
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setContentText("The text field is a required field.");
                        alert.showAndWait();
                    }else{
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Login Error");
                        alert.setContentText("Invalid login. Please try again.");
                        alert.showAndWait();
                    }
                }
        }); 
       
        
       Button reg = new Button();
       reg.setText("Register");
       reg.setOnAction(e ->{
            u.setName(name.getText());
            u.setUsername(usern.getText());
            u.setPassword(password.getText());

            if (name.getText().length()== 0 || usern.getText().length() == 0 || password.getText().length()==0) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("The text field is a required field.");
                alert.showAndWait();
            } else {
                try(PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter("LoginInfo.txt", true)))){
                    out.println(name.getText());
                    out.println(usern.getText());
                    out.println(password.getText());
                    out.println(" ");
                } catch (IOException ie) {
                
                }
                displayOrderReceipt(name.getText());
            }
        }); 
       
        HBox namePanel = new HBox(20);
        namePanel.getChildren().addAll(nameLabel, name,login);
    	namePanel.setAlignment(Pos.CENTER);
       
        HBox usernPanel = new HBox(20);
        usernPanel.getChildren().addAll(usernLabel, usern,reg);
    	usernPanel.setAlignment(Pos.CENTER);
        
        HBox passPanel = new HBox(20);
       passPanel.getChildren().addAll(pass, password,test);
    	passPanel.setAlignment(Pos.CENTER);
       
      
        VBox root = new VBox(20);
    	root.getChildren().addAll( namePanel, usernPanel,passPanel);
    	root.setAlignment(Pos.CENTER);
        root.setBackground(Background.fill(Color.BISQUE));
        
        Scene scene = new Scene(root, 480,480);
         startScreenStage.setTitle("Login");
         startScreenStage.setScene(scene);
         startScreenStage.show();
}

    private void displayOrderReceipt(String name) {
        StringBuilder receipt = new StringBuilder();
        double total=0.00, itemTotal;
        menuItems = (ArrayList<Product>) menuItems.stream().distinct().collect(Collectors.toList());
        for (Product productItem : menuItems) {
            
            int quantity = productItem.getQuantity();
                if (quantity > 0) {
                itemTotal = quantity * productItem.getPrice();
                receipt.append(productItem.getName()).append(": ")
                .append(quantity).append(" x RM")
                .append(String.format("%.2f",productItem.getPrice())).append(" = RM")
                .append(String.format("%.2f",itemTotal)).append("\n");
        total += itemTotal;
        }
        
    }
        
    String orderSummary = receipt.toString();
    String comfirmation = ("Hi "+ name+" ! Here's the summary of your order:\n\n" + orderSummary +"\nTotal: RM" + String.format("%.2f",total));

    Alert summaryAlert = new Alert(Alert.AlertType.INFORMATION);
    summaryAlert.setHeaderText(null);
    summaryAlert.setContentText(comfirmation);
    summaryAlert.showAndWait();

    Alert completedAlert = new Alert(Alert.AlertType.INFORMATION);
    completedAlert.setHeaderText(null);
    completedAlert.setContentText("The ordering process is completed.\nThank you and have a nice day!");
    completedAlert.showAndWait();
    }
   

    public static void main(String[] args) {
        Application.launch(args);
    }
}
 