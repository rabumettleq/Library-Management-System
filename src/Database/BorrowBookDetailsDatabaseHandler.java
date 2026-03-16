package Database;

import Model.BorrowBookDetails;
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

public class BorrowBookDetailsDatabaseHandler {
    public static SimpleIntegerProperty AllBorrowedcount = new SimpleIntegerProperty(0);
    public static SimpleIntegerProperty Pendingcount = new SimpleIntegerProperty(0);
    public static SimpleIntegerProperty Approvedcount = new SimpleIntegerProperty(0);
    
    public static ObservableList<BorrowBookDetails> getBorrowBookDetailsData() {
        Connection conn = DatabaseConnection.getInstance();
        ObservableList<BorrowBookDetails> tempBorrowBookDetails= FXCollections.observableArrayList();
        try {
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement("select * from borrowbookdetails");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tempBorrowBookDetails.add(new BorrowBookDetails(rs.getInt("userId"), rs.getString("userName"), rs.getString("userImage"), rs.getInt("bookId"), rs.getString("booktitle"), rs.getString("bookImage"), rs.getString("status"), rs.getString("deliverDate")));
            }
        } catch (SQLException ex) {
            Logger.getLogger(BorrowBookDetailsDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }

        return tempBorrowBookDetails;
    }

    public static void AddBorrowBookDetails(BorrowBookDetails borrowBookDetails) {
        Connection conn = DatabaseConnection.getInstance();
        try {
            String query = "INSERT INTO borrowbookdetails (userId, userName, userImage, bookId, booktitle, bookImage, status) VALUES ( ?, ?, ?, ?, ?, ?, ?);";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.setInt(1, borrowBookDetails.getUserId());
            ps.setString(2, borrowBookDetails.getUserName());
            ps.setString(3, borrowBookDetails.getUserImage());
            ps.setInt(4, borrowBookDetails.getBookId());
            ps.setString(5, borrowBookDetails.getBookTitle());
            ps.setString(6, borrowBookDetails.getBookImage());
            ps.setString(7, borrowBookDetails.getStatus());
            ps.execute();
            updateCount("All");
            updateCount(borrowBookDetails.getStatus());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "AddBorrowBookDetails Failed: " + ex.getMessage());
            Logger.getLogger(BorrowBookDetailsDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void UpdateStatusOfBorrowBookDetails(BorrowBookDetails borrowBookDetails) {
        Connection conn = DatabaseConnection.getInstance();
        try {
            String query = "UPDATE borrowbookdetails SET status = '"+ borrowBookDetails.getStatus() + "', deliverDate= '"+borrowBookDetails.getDeliverDate()+"' WHERE userId = " + borrowBookDetails.getUserId()+ " && bookId = "+borrowBookDetails.getBookId()+";";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.execute();
            updateCount("All");
            updateCount(borrowBookDetails.getStatus());
            updateCount("Pending");
            updateCount("Approved");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "UpdateBorrowBookDetailsFailed: "+ ex.getMessage());

            Logger.getLogger(BorrowBookDetailsDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void DeleteBorrowBookDetails(BorrowBookDetails borrowBookDetails) {
        Connection conn = DatabaseConnection.getInstance();
        try {
            String query = "delete from borrowbookdetails WHERE userId = " + borrowBookDetails.getUserId()+ " && bookId = "+borrowBookDetails.getBookId()+";";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.execute();
            updateCount("All");
            updateCount(borrowBookDetails.getStatus());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "DeleteBorrowBookDetails Failed: "+ ex.getMessage());
            Logger.getLogger(BorrowBookDetailsDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void getBorrowedBooksCount(String status) {
        Connection conn = DatabaseConnection.getInstance();
        try {
            PreparedStatement ps;
            if(status.equals("All")){
                ps = (PreparedStatement) conn.prepareStatement("select count(*) As count from borrowbookdetails");
            }else{
                ps = (PreparedStatement) conn.prepareStatement("select count(*) As count from borrowbookdetails Where status = '"+status+"';");
            }
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                if(status.equals("Pending")){
                    Pendingcount.setValue(rs.getInt("count"));}
                else if(status.equals("Approved")){
                    Approvedcount.setValue(rs.getInt("count"));
                }else{
                    AllBorrowedcount.setValue(rs.getInt("count"));}
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Get Borrowed Books Count Failed: "+ ex.getMessage());
            Logger.getLogger(UserDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private static void updateCount(String status) {
        getBorrowedBooksCount(status);
    }
}
