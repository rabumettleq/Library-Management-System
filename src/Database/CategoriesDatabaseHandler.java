package Database;

import Model.Book;
import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javax.swing.JOptionPane;

public class CategoriesDatabaseHandler {

    public static ObservableList<String> getCategoriesData() {
        Connection conn = DatabaseConnection.getInstance();
        ObservableList<String> tempCategories = FXCollections.observableArrayList();
        try {
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement("select * from categories");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tempCategories.add(rs.getString("name"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(CategoriesDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }

        return tempCategories;
    }

    public static void AddCategory(String Category) {
        Connection conn = DatabaseConnection.getInstance();
        try {
            String query = "INSERT INTO categories (name) VALUES (?);";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.setString(1, Category);
            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "AddCategory Failed: " + ex.getMessage());
            Logger.getLogger(CategoriesDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
