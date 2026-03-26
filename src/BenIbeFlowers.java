import java.awt.*;
import java.util.Random;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.NoSuchElementException;

import javax.swing.*;
import java.sql.*;
import java.util.Scanner;

public class BenIbeFlowers extends JFrame{
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/benibeflowers_official";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    // JDBC variables for opening, closing, and managing connection
    private static Connection connection;

    final private Font mainFont = new Font("Segoe print", Font.BOLD, 18);

    public void initialize(){
        JLabel lbLoginForm = new JLabel("Login Form", SwingConstants.CENTER);
        JTextField tfEmail;
        lbLoginForm.setFont(mainFont);
        JPasswordField pfPassword;

        JLabel lbEmail = new JLabel("Email");
        lbEmail.setFont(mainFont);

        tfEmail = new JTextField();
        tfEmail.setFont(mainFont);

        JLabel lbPassword = new JLabel("Password");
        lbPassword.setFont(mainFont);

        pfPassword = new JPasswordField();
        pfPassword.setFont(mainFont);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(0, 1, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        formPanel.add(lbLoginForm);
        formPanel.add(lbEmail);
        formPanel.add(tfEmail);
        formPanel.add(lbPassword);
        formPanel.add(pfPassword);

        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(mainFont);
        btnLogin.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
            
                    
                String email = tfEmail.getText();
                String password = String.valueOf(pfPassword.getPassword());
                User user = getAuthenticatedUser(email, password);

                while (user!=null){
                    dispose();
                    Scanner scanner = new Scanner(System.in);
                    System.out.print("BEN IBE FLOWERS:\n[1] INSERT\n[2] UPDATE\n[3] DELETE\n[4] LOOK\n[5] FIND\n[6] EXIT\nCHOOSE A NUMBER: ");
                    int choice = scanner.nextInt();
                    
                    if(choice==1){
                        try {
                            // Connect to MySQL database
                            connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                            // Take user input
                            Scanner insert = new Scanner(System.in);
                            System.out.print("Enter Flower Name: ");
                            String name = insert.nextLine();
                            System.out.print("Enter How Many Stock: ");
                            int stock = insert.nextInt();
                            System.out.print("Enter Age: ");
                            int age = insert.nextInt();
                            System.out.print("Enter Price: ");
                            int price = insert.nextInt();
                            System.out.print("Enter Email: ");
                            insert.nextLine();
                            String email1 = insert.nextLine();
                            System.out.print("Enter Password: ");
                            int password1 = insert.nextInt();
                            System.out.println("Data inserted successfully.");
                            
                            //Admin Id
                            Random random = new Random();
                            int randomId = random.nextInt(100000);

                            // Insert data into the database
                            insertData(name, stock, age, price);
                            insertAdmin(randomId, email1, password1);
                
                
                        } catch (SQLException i) {
                            i.printStackTrace();
                        } finally {
                            // Close the connection
                            if (connection != null) {
                                    try {
                                        connection.close();
                                    } catch (SQLException i) {
                                        i.printStackTrace();
                                    }
                                }
                            }
                        }
                    if(choice==2){
                        try (Connection connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD)) {
                            Scanner input = new Scanner(System.in);
                            // Prompt user for input
            
                            System.out.print("Update: \n[1] Age\n[2] Stock\nChoose what to Update: ");
                            int update = input.nextInt();

                            if(update==1){
                                int userInputALTER = getALTER(); 
                                int userInputID = getID();
                                String sql = "UPDATE flowers SET age = ? WHERE flower_id = ?";
                                PreparedStatement statement = connection.prepareStatement(sql);

                                statement.setInt(1, userInputALTER); // User input corresponds to the value to be updated
                                statement.setInt(2, userInputID); //  The row to be updated has an ID that the User has inputted
                            
                                int rowsAffected = statement.executeUpdate();
                                
                                if (rowsAffected > 0) {
                                    System.out.println("Row updated successfully.");
                                }
                                else {
                                    System.out.println("No rows were updated.");
                                }
                            }
                            if(update==2){
                                int userInputALTER = getALTER();
                                int userInputID = getID(); 
                                // Prepare the SQL statement
                                String sql = "UPDATE flowers SET stock = ? WHERE flower_id = ?";
                                PreparedStatement statement = connection.prepareStatement(sql);
                                
                                // Set values based on user input
                                statement.setInt(1, userInputALTER); // User input corresponds to the value to be updated
                                statement.setInt(2, userInputID); // The row to be updated
                    
                                // Execute the update
                                int rowsAffected = statement.executeUpdate();
                                
                                // Check if any rows were affected
                                if (rowsAffected > 0) {
                                    System.out.println("Row updated successfully.");
                                } else {
                                    System.out.println("No rows were updated.");
                                    }
                                }
                                } catch (SQLException i) {
                                        i.printStackTrace();
                                    
                                 }
                                }
                    if(choice==3){
                        Scanner del = new Scanner(System.in);
                        System.out.println("Choose TABLE to DELETE data [1-Flowers/2-Users]:\nChoose a number:  ");
                        int delete = del.nextInt();
                        if(delete==1){
                            try (Connection conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                            ) {
                                String deleteQuery = "DELETE FROM flowers WHERE flower_id = ?";

                                // Prompt user for the ID of the row to delete
                                System.out.print("Enter the ID of the row you want to delete: ");
                                int rowId = del.nextInt();

                                // Create a prepared statement
                                try (PreparedStatement pstmt = conn.prepareStatement(deleteQuery)) {
                                    // Set the ID parameter
                                    pstmt.setInt(1, rowId);

                                    // Execute the delete query
                                    int rowsAffected = pstmt.executeUpdate();
                                    
                                    // Check if any row was deleted
                                    if (rowsAffected > 0) {
                                        System.out.println("Row deleted successfully.");
                                    } else {
                                        System.out.println("No row found with the specified ID.");
                                    }
                                }
                            } catch (SQLException i) {
                                System.out.println("Error deleting row: " + i.getMessage());
                            }
                        }
                        if(delete==2){
                            PreparedStatement preparedStatement = null;

                            try {
                                // Connect to the database
                                Connection connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                    
                                Scanner name = new Scanner(System.in);
                                System.out.println("Enter the name of the user to be deleted:");
                                String userName = name.nextLine();

                                // Step 1: Find the customer_id by customer_name
                                int customerId = findCustomerIdByName(connection, userName);
                    
                                // Step 2: Delete orders by customer_id
                                deleteOrdersByCustomerId(connection, customerId);
                    
                                // Step 3: Delete customer by customer_id
                                deleteCustomerByCustomerId(connection, customerId);
                    
                                // Close the connection
                                connection.close();
                    
                            } catch (SQLException I) {
                                I.printStackTrace();
                            }
                        }
                    
                
                        }
                    if(choice==4){
                                Connection conn = null;
                                Statement stmt = null;
                                ResultSet rs = null;
                                Scanner input = new Scanner(System.in);
                                System.out.print("Choose a TABLE to DISPLAY \n[1] Flowers\n[2] Customers\nChoose a number: ");
                                int display = input.nextInt();
                                if(display==1){
                                        try {
                                            // Establishing a connection to the database
                                            conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);

                                            // Creating a statement object
                                            stmt = conn.createStatement();

                                            // Defining the SQL query to retrieve all data from a table
                                            String sqlQuery = "SELECT * FROM flowers";

                                            // Executing the query
                                            rs = stmt.executeQuery(sqlQuery);

                                            // Iterating through the result set and printing the data
                                            while (rs.next()) {
                                                
                                                String column1 = rs.getString("flower_id");
                                                String column2 = rs.getString("flower_name");
                                                String column3 = rs.getString("stock");
                                                String column4 = rs.getString("age");
                                                String column5 = rs.getString("price");

                                                System.out.println("ID: " + column1 + " Name: " + column2
                                                + " Stock: " + column3 + " Age: " + column4 + " Price: " + column5);
                                                
                                            }
                                        } catch (SQLException i) {
                                            i.printStackTrace();
                                        } finally {
                                            // Closing the resources in a finally block to ensure they are always closed
                                            try {
                                                if (rs != null) rs.close();
                                                if (stmt != null) stmt.close();
                                                if (conn != null) conn.close();
                                            } catch (SQLException i) {
                                                i.printStackTrace();
                                            }
                                        }
                                    }
                                if(display==2){
                                    try {
                                        // Establishing a connection to the database
                                        conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);

                                        // Creating a statement object
                                        stmt = conn.createStatement();

                                        // Defining the SQL query to retrieve all data from a table
                                        String sqlQuery = "SELECT * FROM customers";

                                        // Executing the query
                                        rs = stmt.executeQuery(sqlQuery);

                                        // Iterating through the result set and printing the data
                                        while (rs.next()) {
                                            
                                            String column1 = rs.getString("customer_id");
                                            String column2 = rs.getString("customer_name");
                                            String column3 = rs.getString("address");
                                            String column4 = rs.getString("phone_number");

                                            System.out.println("ID: " + column1 + " Name: " + column2
                                            + " Address: " + column3 + " Mobile Number: " + column4);
                                            
                                        }
                                    } catch (SQLException i) {
                                        i.printStackTrace();
                                    } finally {
                                        // Closing the resources in a finally block to ensure they are always closed
                                        try {
                                            if (rs != null) rs.close();
                                            if (stmt != null) stmt.close();
                                            if (conn != null) conn.close();
                                        } catch (SQLException i) {
                                            i.printStackTrace();
                                        }
                                    }
                                }
                                
                            }
                    if(choice==5){
                        Scanner input = new Scanner(System.in);
                        System.out.print("Choose a TABLE to SEARCH in \n[1] Flowers\n[2] Users\nChoose a number: ");
                        int search = input.nextInt();
                        if(search==1){
                            try (Connection conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD)) {
                                // Prompt the user to input an ID
                                Scanner find = new Scanner(System.in);
                                System.out.print("Enter ID to search: ");
                                int id = find.nextInt();
                                
                                // SQL query to find the specific ID
                                String sql = "SELECT * FROM flowers WHERE flower_id = ?";
                                try (PreparedStatement statement = conn.prepareStatement(sql)) {
                                    statement.setInt(1, id);
                                    ResultSet resultSet = statement.executeQuery();
                    
                                    // Check if the result set contains any rows
                                    if (resultSet.next()) {
                                        // If found, print the details
                                        System.out.println("ID found!");
                                        System.out.println("ID: " + resultSet.getInt("flower_id"));
                                        System.out.println("Name: " + resultSet.getString("flower_name"));
                                        System.out.println("Stock: " + resultSet.getString("stock"));
                                        System.out.println("Age: " + resultSet.getString("age"));
                                        System.out.println("Price: " + resultSet.getString("price"));
                                        // Add more columns as needed
                                    } else {
                                        // If not found, inform the user
                                        System.out.println("ID not found!");
                                    }
                                }
                            } catch (SQLException i) {
                                i.printStackTrace();
                            }
                         }
                        if(search==2){
                                // Prompt the user to input an ID
                                Scanner find = new Scanner(System.in);
                                System.out.print("Enter NAME to search: ");
                                String nameToSearch = find.nextLine();
                                
                                // SQL query to find the specific ID
                                try {
                                    Connection connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                        
                                    String sql = "SELECT * FROM customers WHERE customer_name = ?";
                                    PreparedStatement statement = connection.prepareStatement(sql);
                                    statement.setString(1, nameToSearch);
                        
                                    ResultSet resultSet = statement.executeQuery();
                        
                                    if (resultSet.next()) {
                                        int id = resultSet.getInt("customer_id");
                                        String name = resultSet.getString("customer_name");
                                        // Retrieve columns
                                        System.out.println("\nName found!");
                                            System.out.println("ID: " + resultSet.getInt("customer_id"));
                                            System.out.println("Name: " + resultSet.getString("customer_name"));
                                            System.out.println("Address: " + resultSet.getString("address"));
                                            System.out.println("Mobile Number: " + resultSet.getString("phone_number"));
                                            String sqlFind = "SELECT orders.* " +
                                                            "FROM orders " +
                                                            "JOIN customers ON orders.customer_id = customers.customer_id " +
                                                            "WHERE customers.customer_name = ?";

                                                try (Connection conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                                                    PreparedStatement pstmt = conn.prepareStatement(sqlFind)) {
                                                    
                                                    

                                                    // Set the customer_name parameter in the SQL query
                                                    pstmt.setString(1, nameToSearch);

                                                    // Execute the query
                                                    ResultSet rs = pstmt.executeQuery();

                                                    // Iterate over the result set and display data
                                                    while (rs.next()) {
                                                        int orderId = rs.getInt("order_id");
                                                        int customerId = rs.getInt("customer_id");
                                                        int flowerID = rs.getInt("flower_id");
                                                        int orderQuantity = rs.getInt("quantity");
                                                        int orderTotal = rs.getInt("total_cost");
                                                        String orderType = rs.getString("type");

                                                        System.out.println("Order ID: " + orderId);
                                                        System.out.println("Customer ID: " + customerId);
                                                        System.out.println("Quantity: " + flowerID);
                                                        System.out.println("Order ID: " + orderQuantity);
                                                        System.out.println("Customer ID: " + orderTotal);
                                                        System.out.println("Quantity: " + orderType);
                                                        System.out.println();
                                                        }
                                                        } catch (SQLException i) {
                                                            System.out.println("SQL Exception: " + i.getMessage());
                                                        }
                                    }
                                    else{
                                        System.out.println("No Name Found!");
                                    }
                        
                                    resultSet.close();
                                    statement.close();
                                    connection.close();
                                } catch (SQLException i) {
                                    i.printStackTrace();
                                }
                            }
                }
                    if(choice==6){
                        System.out.println("Thank You for using our program!");
                        System.exit(0);;
                    };
                }
                if(user==null) {
                    JOptionPane.showMessageDialog(BenIbeFlowers.this, "Email or Password Invalid", "Try Again", JOptionPane.ERROR_MESSAGE);
                }

            }
            
        });
    

        JButton btnCancel = new JButton("Cancel");
        btnCancel.setFont(mainFont);
        btnCancel.addActionListener(new ActionListener() {
            
            @Override
            public void actionPerformed(ActionEvent e){
            dispose();
            }
        });

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(1, 2, 10, 0));
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        buttonsPanel.add(btnLogin);
        buttonsPanel.add(btnCancel);



        add(formPanel, BorderLayout.NORTH);
        add(buttonsPanel, BorderLayout.SOUTH);



        setTitle("Login Form");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(400,500);
        setMinimumSize(new Dimension(350, 450));
        //setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }



    private User getAuthenticatedUser(String email, String password){
        User user = null;

        final String DB_URL = "jdbc:mysql://localhost/benibeflowers_official";
        final String USERNAME = "root";
        final String PASSWORD = "";

        try {
            Connection conn = DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);

            String sql = "SELECT * FROM admins WHERE email=? AND password=?";
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);

            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()){
                user = new User();
                user.login_id = resultSet.getString("login_id");
                user.email = resultSet.getString("email");
                user.password = resultSet.getString("password");
                user.date = resultSet.getString("date");
            }

            preparedStatement.close();
            conn.close();
        }catch(Exception e){
            System.out.println("Database connection failed!");
        }


        return user;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int validation = 1;
        while(validation==1){
        System.out.print("BEN IBE FLOWERS:\n[1] Order\n[2] Manage\n[3] Exit\nCHOOSE A NUMBER: ");
        int choice = scanner.nextInt();
        if(choice==1){
        try {
            // Connect to MySQL database
            connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);

            Random random = new Random();
            int randomId = random.nextInt(100000);

            String sqlFlowers = "SELECT * FROM flowers";

            // Take user input
            Scanner insert = new Scanner(System.in);
            System.out.println("Choose FLOWER to ORDER: ");
            try (Connection conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                          Statement stmt = conn.createStatement();
                          ResultSet rs = stmt.executeQuery(sqlFlowers)) {
             
                         // Iterate over the result set and display data
                         while (rs.next()) {
                             int flowerId = rs.getInt("flower_id");
                             String flowerName = rs.getString("flower_name");
             
                             System.out.println("[" + flowerId + "]" + " " + flowerName);
                         }
                     } catch (SQLException e) {
                         System.out.println("SQL Exception: " + e.getMessage());
                     }
            System.out.println("-------------------");
            System.out.print("Enter ID: ");
            int flowerID = insert.nextInt();
            System.out.print("Enter Name: ");
            insert.nextLine();
            String name = insert.nextLine();
            System.out.print("Enter Address: ");
            String address = insert.nextLine();
            System.out.print("Enter Mobile Number: ");
            long phone_number = insert.nextLong();
            System.out.print("Enter Quantity: ");
            insert.nextLine();
            int quantity = insert.nextInt();
            System.out.print("Enter Type [Deliver(D)/Pickup(P)]: ");
            insert.nextLine();
            String type = insert.nextLine();
            // SQL query to multiply price and quantity
            String query = "SELECT f.price * ? AS total_cost " +
            "FROM flowers f " +
            "WHERE f.flower_id = ?";

                try (
                // Establishing the database connection
                Connection conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                // Creating a prepared statement
                PreparedStatement preparedStatement = conn.prepareStatement(query);
                ) {
                    // Set parameters for the prepared statement
                    preparedStatement.setInt(1, quantity);
                    preparedStatement.setInt(2, flowerID);

                    // Executing the query
                    ResultSet resultSet = preparedStatement.executeQuery();


                    // Process the result set
                    if (resultSet.next()) {
                    double totalCost = resultSet.getDouble("total_cost");
                    System.out.println("Total Cost: " + totalCost);

                    // Insert data into the database
                    insertUser(randomId, name, address, phone_number);
                    insertOrder(randomId, flowerID, quantity, totalCost, type);

                    System.out.println("Data inserted successfully.");
                    } else {
                    System.out.println("No flower found with the provided ID: " + flowerID);
                    }
                } catch (SQLException e) {
                e.printStackTrace();
            }
            String subquery = "SELECT flowers.stock - ? AS remaining_stock " +
            "FROM flowers " +
            "WHERE flowers.flower_id = ?";

                try (
                // Establishing the database connection
                Connection con = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                // Creating a prepared statement
                PreparedStatement pStatement = con.prepareStatement(subquery)
                ) {
                    // Set parameters for the prepared statement
                    pStatement.setInt(1, quantity);
                    pStatement.setInt(2, flowerID);

                    // Execute the query
                    ResultSet resultSub = pStatement.executeQuery();

                    // Process the result
                    if (resultSub.next()) {
                    int remainingStock = resultSub.getInt("remaining_stock");
                    String updateQuery = "UPDATE flowers SET stock = ? WHERE flower_id = ?";

                    try (
                        // Establishing the database connection
                        Connection conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                        // Creating a prepared statement
                        PreparedStatement preparedStatement = conn.prepareStatement(updateQuery)
                    ) {
                        // Set the new stock value and flower ID as parameters
                        preparedStatement.setInt(1, remainingStock);
                        preparedStatement.setInt(2, flowerID);
            
                        // Execute the update query
                        int rowsAffected = preparedStatement.executeUpdate();
            
                        // Output the result
                        System.out.println("-------------------");
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    } else {
                    System.out.println("No flower found with the provided ID: " + flowerID);
                    }
                } catch (SQLException e) {
                e.printStackTrace();
                }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Close the connection
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            
        }
        }
    if(choice==2){
        validation = 0;
        BenIbeFlowers benIbeFlowers = new BenIbeFlowers();
        benIbeFlowers.initialize();
    }
    if(choice==3){
        System.out.println("Thank You for using our Program ! ");
        validation = 0;
    }
    }
        
    }
    private static void insertData(String name, int stock, int age, int price) throws SQLException {
        String query = "INSERT INTO flowers (flower_name, stock, age, price) VALUES (?, ?, ?, ?)";

        
        PreparedStatement preparedStatement = connection.prepareStatement(query);

        // Set parameters for the prepared statement
        preparedStatement.setString(1, name);
        preparedStatement.setInt(2, stock);
        preparedStatement.setInt(3, age);
        preparedStatement.setInt(4, price);

        // Execute the query
        preparedStatement.executeUpdate();

        // Close the prepared statement
        preparedStatement.close();
    }

    private static void insertAdmin(int randomId, String email1, int password1) throws SQLException {
        String query = "INSERT INTO admins (login_id, email, password) VALUES (?, ?, ?)";

        
        PreparedStatement preparedStatement = connection.prepareStatement(query);

        // Set parameters for the prepared statement
        preparedStatement.setInt(1, randomId);
        preparedStatement.setString(2, email1);
        preparedStatement.setInt(3, password1);

        // Execute the query
        preparedStatement.executeUpdate();

        // Close the prepared statement
        preparedStatement.close();
    }

    private static void insertUser(int id, String name, String address, long phone_number) throws SQLException {
        String query = "INSERT INTO customers (customer_id, customer_name, address, phone_number) VALUES (?, ?, ?, ?)";
    
        
        PreparedStatement preparedStatement = connection.prepareStatement(query);
    
        // Set parameters for the prepared statement
        preparedStatement.setInt(1, id);
        preparedStatement.setString(2, name);
        preparedStatement.setString(3, address);
        preparedStatement.setLong(4, phone_number);
    
        // Execute the query
        preparedStatement.executeUpdate();
    
        // Close the prepared statement
        preparedStatement.close();
    }

    private static void insertOrder(int randomId, int flowerID, int quantity, double totalCost, String type) throws SQLException {
        String query = "INSERT INTO orders (customer_id, flower_id, quantity, total_cost, type) VALUES (?, ?, ?, ?, ?)";
    
        
        PreparedStatement preparedStatement = connection.prepareStatement(query);
    
        // Set parameters for the prepared statement
        preparedStatement.setInt(1, randomId);
        preparedStatement.setInt(2, flowerID);
        preparedStatement.setInt(3, quantity);
        preparedStatement.setDouble(4, totalCost);
        preparedStatement.setString(5, type);
    
        // Execute the query
        preparedStatement.executeUpdate();
    
        // Close the prepared statement
        preparedStatement.close();
    }



    // Method to get user input
    private static int getALTER() {
        Scanner scanner = new Scanner(System.in);
           System.out.print("Enter New Int: ");
           int alter = scanner.nextInt();
       return alter;
   }
   private static int getID() {
    Scanner scanner = new Scanner(System.in);
       System.out.print("Enter ID Number: ");
       int id = scanner.nextInt();
   return id;
}
// Method to find customer_id by customer_name
private static int findCustomerIdByName(Connection connection, String userName) throws SQLException {
    int customerId = -1; // Default value if customer not found

    // Create a statement
    Statement statement = connection.createStatement();

    // SQL query to find customer_id by customer_name
    String sqlQuery = "SELECT customer_id FROM customers WHERE customer_name = '" + userName + "'";

    // Execute the query
    ResultSet resultSet = statement.executeQuery(sqlQuery);

    // Check if any results are returned
    if (resultSet.next()) {
        // Retrieve the customer_id from the result set
        customerId = resultSet.getInt("customer_id");
    } else {
        System.out.println("Customer not found: " + userName);
    }

    // Close resources
    resultSet.close();
    statement.close();

    return customerId;
}

// Method to delete orders by customer_id
private static void deleteOrdersByCustomerId(Connection connection, int customerId) throws SQLException {
    // Create a statement
    Statement statement = connection.createStatement();

    // SQL query to delete orders by customer_id
    String sqlDelete = "DELETE FROM orders WHERE customer_id = " + customerId;

    // Execute the delete query
    int rowsAffected = statement.executeUpdate(sqlDelete);

    System.out.println("Deleted " + rowsAffected + " orders for customer_id: " + customerId);

    // Close the statement
    statement.close();
}

// Method to delete customer by customer_id
private static void deleteCustomerByCustomerId(Connection connection, int customerId) throws SQLException {
    // Create a statement
    Statement statement = connection.createStatement();

    // SQL query to delete customer by customer_id
    String sqlDelete = "DELETE FROM customers WHERE customer_id = " + customerId;

    // Execute the delete query
    int rowsAffected = statement.executeUpdate(sqlDelete);

    System.out.println("Deleted customer with customer_id: " + customerId);

    // Close the statement
    statement.close();
}
}