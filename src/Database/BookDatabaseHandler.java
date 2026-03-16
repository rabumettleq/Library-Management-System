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

public class BookDatabaseHandler {

    public static ObservableList<Book> getBookData() {
        Connection conn = DatabaseConnection.getInstance();
        ObservableList<Book> tempBooks = FXCollections.observableArrayList();
        try {
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement("select * from books");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tempBooks.add(new Book(rs.getInt("id"), rs.getString("bookImagePath"), rs.getString("title"), rs.getString("author"), rs.getString("category"), rs.getString("isbn"), rs.getString("publishDate"), rs.getInt("copyCount"), rs.getInt("pageCount"), rs.getString("publisher"), rs.getString("language")));
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }

        return tempBooks;
    }

    public static int AddBook(Book book) {
        Connection conn = DatabaseConnection.getInstance();
        int bookId = -1;
        try {
            String query = "INSERT INTO books (bookImagePath, title, author, category, isbn, publishDate, copyCount, pageCount, publisher, language) VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, book.getBookImagePath());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setString(4, book.getCategory());
            ps.setString(5, book.getIsbn());
            ps.setString(6, book.getPublishDate());
            ps.setInt(7, book.getCopyCount());
            ps.setInt(8, book.getPageCount());
            ps.setString(9, book.getPublisher());
            ps.setString(10, book.getLanguage());
            ps.execute();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                bookId = rs.getInt(1);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "AddBook Failed: " + ex.getMessage());
            Logger.getLogger(BookDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return bookId;
    }

    public static void UpdateBook(Book book) {
        Connection conn = DatabaseConnection.getInstance();
        try {
            String query = "UPDATE books SET bookImagePath = '" + book.getBookImagePath()+ "', title = '" + book.getTitle()+ "', author = '" + book.getAuthor()+ "', category = '" + book.getCategory()+ "', isbn = '" + book.getIsbn()+ "', publishDate = '" + book.getPublishDate()+ "', copyCount = '" + book.getCopyCount()+ "', pageCount = '" + book.getPageCount()+"', publisher = '" + book.getPublisher()+"', language = '" + book.getLanguage()+ "' WHERE id = " + book.getId() + ";";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "UpdateBookFailed: "+ ex.getMessage());

            Logger.getLogger(BookDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void UpdateCopyCountOfBook(Book book) {
        Connection conn = DatabaseConnection.getInstance();
        try {
            String query = "UPDATE books SET copyCount = '" + book.getCopyCount()+ "' WHERE id = " + book.getId() + ";";
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "UpdateCopyCountOfBookFailed: "+ ex.getMessage());

            Logger.getLogger(BookDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void DeleteBook(Book book) {
        Connection conn = DatabaseConnection.getInstance();
        try {
            String query = "delete from books WHERE id = " + book.getId();
            PreparedStatement ps = (PreparedStatement) conn.prepareStatement(query);
            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "DeleteBook Failed: "+ ex.getMessage());
            Logger.getLogger(BookDatabaseHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
