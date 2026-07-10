package classRoom;

import java.sql.*;

// Using "extends Person" here makes PersonDAO a child of Person
public class PersonDAO extends Person {

    // Because Person has a constructor, the child must have one too
    public PersonDAO(String name, long rollNumber) {
        super(name, rollNumber);
    }

    private String url = "jdbc:mysql://localhost:3306/your_database_name";
    private String user = "Abhilashreddy";
    private String password = "Abhi";

    public void saveToDatabase() {
        String query = "INSERT INTO persons (roll_number, name, is_present) VALUES (?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            // Now you can call the methods directly because of inheritance
            pstmt.setLong(1, this.getRollNumber()); 
            pstmt.setString(2, this.getName());     
            pstmt.setBoolean(3, this.isPresent());
            
            pstmt.executeUpdate();
            System.out.println("Person saved successfully!");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}