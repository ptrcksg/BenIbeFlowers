import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.NoSuchElementException;

import javax.swing.*;
import java.sql.*;
import java.util.Scanner;

public class LoginForm extends JFrame{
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
                            System.out.print("Enter ID: ");
                            int id = insert.nextInt();
                            System.out.print("Enter Name: ");
                            insert.nextLine();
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
        
                            // Insert data into the database
                            insertData(id, name, stock, age, price, email1, password1);
                
                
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
            
                            System.out.print("Update: \n[1] Age\n[2] stock\nChoose what to Update: ");
                            int update = input.nextInt();

                            if(update==1){
                                int userInputALTER = getALTER(); // Implement this method to get user input
                                int userInputID = getID(); // Implement this method to get user input
                                String sql = "UPDATE flowers SET age = ? WHERE id = ?";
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
                                int userInputALTER = getALTER(); //  Implement this method to get user input
                                int userInputID = getID(); // Implement this method to get user input
                                // Prepare the SQL statement
                                String sql = "UPDATE flowers SET stock = ? WHERE id = ?";
                                PreparedStatement statement = connection.prepareStatement(sql);
                                
                                // Set values based on user input
                                statement.setInt(1, userInputALTER); // User input corresponds to the value to be updated
                                statement.setInt(2, userInputID); // The row to be updated has an ID of 123, change it as per your database schema
                    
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
                                String deleteQuery = "DELETE FROM flowers WHERE id = ?";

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
                            Connection connection = null;
                            PreparedStatement preparedStatement = null;

                            try {
                                // Establishing a connection to the database
                                connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);

                                // Prompt user to input the name of the row to be deleted
                                Scanner name = new Scanner(System.in);
                                System.out.println("Enter the name of the user to be deleted:");
                                String userName = name.nextLine();

                                // SQL query to delete a row based on the provided name
                                String sql = "DELETE FROM users WHERE name = ?";

                                // Creating a prepared statement
                                preparedStatement = connection.prepareStatement(sql);

                                // Setting the parameter for the name in the SQL query
                                preparedStatement.setString(1, userName);

                                // Execute the SQL query
                                int rowsDeleted = preparedStatement.executeUpdate();

                                // Check if any row is deleted
                                if (rowsDeleted > 0) {
                                    System.out.println("User with name '" + userName + "' deleted successfully.");
                                } else {
                                    System.out.println("No user found with name '" + userName + "'.");
                                }
                                } catch (SQLException i) {
                                    i.printStackTrace();
                                } finally {
                                    // Closing the connections
                                    try {
                                        if (preparedStatement != null) {
                                            preparedStatement.close();
                                        }
                                        if (connection != null) {
                                            connection.close();
                                        }
                                    } catch (SQLException ex) {
                                        ex.printStackTrace();
                                    }
                                }
                            }
                
                        }
                    if(choice==4){
                                Connection conn = null;
                                Statement stmt = null;
                                ResultSet rs = null;
                                Scanner input = new Scanner(System.in);
                                System.out.print("Choose a TABLE to DISPLAY \n[1] Flowers\n[2] Users\nChoose a number: ");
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
                                                
                                                String column1 = rs.getString("id");
                                                String column2 = rs.getString("name");
                                                String column3 = rs.getString("stock");
                                                String column4 = rs.getString("age");
                                                String column5 = rs.getString("date");
                                                String column6 = rs.getString("email");
                                                String column7 = rs.getString("password");

                                                System.out.println("ID: " + column1 + " Name: " + column2
                                                + " stock: " + column3 + " Age: " + column4 + " Email: " + column6 + " Date: " + column5);
                                                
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
                                        String sqlQuery = "SELECT * FROM users";

                                        // Executing the query
                                        rs = stmt.executeQuery(sqlQuery);

                                        // Iterating through the result set and printing the data
                                        while (rs.next()) {
                                            
                                            String column1 = rs.getString("id");
                                            String column2 = rs.getString("name");
                                            String column3 = rs.getString("address");
                                            String column4 = rs.getString("phone_number");
                                            String column5 = rs.getString("quantity");
                                            String column6 = rs.getString("type");
                                            String column7 = rs.getString("total_cost");

                                            System.out.println("ID: " + column1 + " Name: " + column2
                                            + " Address: " + column3 + " Mobile Number: " + column4 + " Quantity: " + column5 + " Type: " + column6 + " Total Cost: " + column7);
                                            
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
                                String sql = "SELECT * FROM flowers WHERE id = ?";
                                try (PreparedStatement statement = conn.prepareStatement(sql)) {
                                    statement.setInt(1, id);
                                    ResultSet resultSet = statement.executeQuery();
                    
                                    // Check if the result set contains any rows
                                    if (resultSet.next()) {
                                        // If found, print the details
                                        System.out.println("ID found!");
                                        System.out.println("ID: " + resultSet.getInt("id"));
                                        System.out.println("Name: " + resultSet.getString("name"));
                                        System.out.println("stock: " + resultSet.getString("stock"));
                                        System.out.println("Age: " + resultSet.getString("age"));
                                        System.out.println("Email: " + resultSet.getString("email"));
                                        System.out.println("Date: " + resultSet.getString("date"));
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
                        
                                    String sql = "SELECT * FROM users WHERE name = ?";
                                    PreparedStatement statement = connection.prepareStatement(sql);
                                    statement.setString(1, nameToSearch);
                        
                                    ResultSet resultSet = statement.executeQuery();
                        
                                    if (resultSet.next()) {
                                        int id = resultSet.getInt("id");
                                        String name = resultSet.getString("name");
                                        // Retrieve columns
                                        System.out.println("Name found!");
                                            System.out.println("ID: " + resultSet.getInt("id"));
                                            System.out.println("Name: " + resultSet.getString("name"));
                                            System.out.println("Address: " + resultSet.getString("address"));
                                            System.out.println("Mobile Number: " + resultSet.getString("phone_number"));
                                            System.out.println("Quantity: " + resultSet.getString("quantity"));
                                            System.out.println("Type: " + resultSet.getString("type"));
                                            System.out.println("Total Cost: " + resultSet.getString("total_cost"));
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
                    JOptionPane.showMessageDialog(LoginForm.this, "Email or Password Invalid", "Try Again", JOptionPane.ERROR_MESSAGE);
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
        System.out.print("BEN IBE FLOWERS:\n[1] Order\n[2] Manage\nCHOOSE A NUMBER: ");
        int choice = scanner.nextInt();
        if(choice==1){
        try {
            // Connect to MySQL database
            connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);

            // Take user input
            Scanner insert = new Scanner(System.in);
            System.out.print("Enter ID: ");
            int id = insert.nextInt();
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
            "WHERE f.id = ?";

                try (
                // Establishing the database connection
                Connection conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                // Creating a prepared statement
                PreparedStatement preparedStatement = conn.prepareStatement(query);
                ) {
                    // Set parameters for the prepared statement
                    preparedStatement.setInt(1, quantity);
                    preparedStatement.setInt(2, id);

                    // Executing the query
                    ResultSet resultSet = preparedStatement.executeQuery();


                    // Process the result set
                    if (resultSet.next()) {
                    double totalCost = resultSet.getDouble("total_cost");
                    System.out.println("Total Cost: " + totalCost);

                    // Insert data into the database
                    insertUser(id, name, address, phone_number, quantity, type, totalCost);
                    System.out.println("Data inserted successfully.");
                    } else {
                    System.out.println("No flower found with the provided ID: " + id);
                    }
                } catch (SQLException e) {
                e.printStackTrace();
            }
            String subquery = "SELECT flowers.stock - ? AS remaining_stock " +
            "FROM flowers " +
            "WHERE flowers.id = ?";

                try (
                // Establishing the database connection
                Connection con = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                // Creating a prepared statement
                PreparedStatement pStatement = con.prepareStatement(subquery)
                ) {
                    // Set parameters for the prepared statement
                    pStatement.setInt(1, quantity);
                    pStatement.setInt(2, id);

                    // Execute the query
                    ResultSet resultSub = pStatement.executeQuery();

                    // Process the result
                    if (resultSub.next()) {
                    int remainingStock = resultSub.getInt("remaining_stock");
                    String updateQuery = "UPDATE flowers SET stock = ? WHERE id = ?";

                    try (
                        // Establishing the database connection
                        Connection conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                        // Creating a prepared statement
                        PreparedStatement preparedStatement = conn.prepareStatement(updateQuery)
                    ) {
                        // Set the new stock value and flower ID as parameters
                        preparedStatement.setInt(1, remainingStock);
                        preparedStatement.setInt(2, id);
            
                        // Execute the update query
                        int rowsAffected = preparedStatement.executeUpdate();
            
                        // Output the result
                        System.out.println("-------------------");
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    } else {
                    System.out.println("No flower found with the provided ID: " + id);
                    }
                } catch (SQLException e) {
                e.printStackTrace();
                }
        
                // Prepare SQL query to fetch data from the flowers table based on the user id
                String sql = "SELECT flowers.* FROM flowers " +
                                "INNER JOIN users ON users.id = flowers.id " +
                                "WHERE users.id = ?";

                try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                    stmt.setInt(1, id);
                    try (ResultSet rs = stmt.executeQuery()) {
                        // Display the results
                        System.out.println("Flowers related to user with id " + id + ":");
                        if (rs.next()) {
                            int flowerId = rs.getInt("id");
                            String flowerName = rs.getString("name");
                            System.out.println("Flower ID: " + flowerId + ", Name: " + flowerName);
                        }
                    }
                }
                catch (SQLException e) {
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
        LoginForm loginForm = new LoginForm();
        loginForm.initialize();
    }
        
    }
    private static void insertData(int id, String name, int stock, int age, int price, String email1, int password1) throws SQLException {
        String query = "INSERT INTO flowers (id, name, stock, age, price, email, password) VALUES (?, ?, ?, ?, ?, ?, ?)";

        // Create a prepared statement
        PreparedStatement preparedStatement = connection.prepareStatement(query);

        // Set parameters for the prepared statement
        preparedStatement.setInt(1, id);
        preparedStatement.setString(2, name);
        preparedStatement.setInt(3, stock);
        preparedStatement.setInt(4, age);
        preparedStatement.setInt(5, price);
        preparedStatement.setString(6, email1);
        preparedStatement.setInt(7, password1);

        // Execute the query
        preparedStatement.executeUpdate();

        // Close the prepared statement
        preparedStatement.close();
    }

    private static void insertUser(int id, String name, String address, long phone_number, int quantity, String type, double total_cost) throws SQLException {
        String query = "INSERT INTO users (id, name, address, phone_number, quantity, type, total_cost) VALUES (?, ?, ?, ?, ?, ?, ?)";
    
        // Create a prepared statement
        PreparedStatement preparedStatement = connection.prepareStatement(query);
    
        // Set parameters for the prepared statement
        preparedStatement.setInt(1, id);
        preparedStatement.setString(2, name);
        preparedStatement.setString(3, address);
        preparedStatement.setLong(4, phone_number);
        preparedStatement.setInt(5, quantity);
        preparedStatement.setString(6, type);
        preparedStatement.setDouble(7, total_cost);
    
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
}