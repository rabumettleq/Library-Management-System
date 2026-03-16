package Database;

import Model.User;
import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javax.swing.JOptionPane;

public class UserDatabaseHandler {
    public static SimpleIntegerProperty AllUserscount = new SimpleIntegerProperty(0);
    public static SimpleIntegerProperty Adminscount = new SimpleIntegerProperty(0);
    public static SimpleIntegerProperty Librarianscount = new SimpleIntegerProperty(0);
    public static SimpleIntegerProperty Userscount = new SimpleIntegerProperty(0);
    
    public static ObservableList<User> getUserData() {
        Connection conn = DatabaseConnection.getInstance();
        ObservableList<User> tempUsers = FXCollections.observableArrayList();
        try {
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement("select * from users");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tempUsers.add(new User(rs.getInt("id"), rs.getString("fullName"), rs.getString("userName"), rs.getString("password"), rs.getString("email"), rs.getString("phone"), rs.getString("role"), rs.getString("profileImagePath")));
            }
        } catch (SQLException ex) {
            Logger.getLogger(UserDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return tempUsers;
        
    }

    public static int AddUser(User user){
        Connection conn = DatabaseConnection.getInstance();
        int userId = -1;
        try {
            String query = "INSERT INTO users (fullName, userName, password, email, phone, role, profileImagePath) VALUES ( ?, ?, ?, ?, ?, ?, ?);";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getUserName());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getPhone());
            ps.setString(6, user.getRole());
            ps.setString(7, user.getProfileImagePath());
            ps.execute();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                userId = rs.getInt(1);
            }
            updateCount("All");
            updateCount(user.getRole());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "AddUser Failed: " + ex.getMessage());
            Logger.getLogger(UserDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return userId;
    }

    public static void UpdateUser(User user){
        Connection conn = DatabaseConnection.getInstance();
        try {
            String query = "UPDATE users SET fullName = '" + user.getFullName() + "', userName = '" + user.getUserName() + "', password = '" + user.getPassword() + "', email = '" + user.getEmail() + "', phone = '" + user.getPhone() + "', role = '" + user.getRole() + "', profileImagePath = '" + user.getProfileImagePath() + "' WHERE id = " + user.getId() + ";";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "UpdateUser Failed: "+ ex.getMessage());
            Logger.getLogger(UserDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public static void DeleteUser(User user){
        Connection conn = DatabaseConnection.getInstance();
        try {
            String query = "delete from users WHERE id = " + user.getId();
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.execute();
            updateCount("All");
            updateCount(user.getRole());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "DeleteUser Failed: "+ ex.getMessage());
            Logger.getLogger(UserDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void getUsersCount(String role) {
        Connection conn = DatabaseConnection.getInstance();
        try {
            PreparedStatement ps;
            if(role.equals("All")){
                ps = (PreparedStatement) conn.prepareStatement("select count(*) As count from users");
            }else{
                ps = (PreparedStatement) conn.prepareStatement("select count(*) As count from users Where role = '"+role+"';");
            }
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                if(role.equals("Admin")){
                    Adminscount.setValue(rs.getInt("count"));}
                else if(role.equals("User")){
                    Userscount.setValue(rs.getInt("count"));}
                else if(role.equals("Librarian")){
                    Librarianscount.setValue(rs.getInt("count"));}
                else{
                    AllUserscount.setValue(rs.getInt("count"));}
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Get Users Count Failed: "+ ex.getMessage());
            Logger.getLogger(UserDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private static void updateCount(String role) {
        getUsersCount(role);
    }
}
