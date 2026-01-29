# DMacFoodOrderingSystem

This project is a digital platform designed to streamline the food ordering process for DMac Fast Food Restaurant. The system allows customers to browse the menu and place orders online, eliminating the need to visit a physical store.

Project Objectives
1. To provide an easy-to-use platform for customers to buy food remotely.
2. To reduce time spent ordering by providing a quick digital interface.

Features
- Welcome Screen: A friendly entry point for users to start their ordering process.
- Interactive Menu: A grid-based menu where users can select items like burgers, fried chicken, and beverages, and set their desired quantities.
- User Authentication: Includes a login and registration system.
    - New user details (name, username, password) are saved to a LoginInfo.txt file.
    - Existing users can log in to proceed to checkout.
- Order Summary & Receipt: Automatically calculates the total price and displays a digital receipt upon successful login/registration.
- Error Handling: Built-in alerts to notify users of empty text fields or invalid login credentials.

System Process Flow
1. Start: Customer opens the system and clicks "Start order now!" on the welcome page.
2. Menu Selection: Customer chooses food items and quantities, then clicks "Checkout".
3. Authentication: Customer logs in or registers. New data is stored in LoginInfo.txt.
4. Receipt: The system displays the order details and the total calculated price.
5. Completion: A final confirmation message appears after the user acknowledges the receipt.

Project Structure (Classes)
- FoodOrderingSystem: Manages the main application flow, including the welcome page, menu display, and login logic.
- Customer: Handles customer data such as name, username, and password.
- Product: A superclass for all menu items, including subclasses for MainDish, Beverages, and Dessert.
- OrderMenu: A utility class used to retrieve the list of available products.

Team Members
1. Nur Amirotul Izzah (2216966) 
2. Wan Afiqah Syahmina (2215512) 
3. Nadhirah (2212502) 
4. Rabiatul Adawiyah (2217808)
