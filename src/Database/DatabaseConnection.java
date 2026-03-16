package Database;

import com.mysql.jdbc.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class DatabaseConnection {

    public static Connection conn = null;

    public static void loadDriver() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Driver Not Found: " + e.getMessage());
        }
    }

    public static Connection getInstance() {
        if (conn == null) {
            loadDriver();
            try {
                conn = (Connection) DriverManager.getConnection("jdbc:mysql://127.0.0.1/librarymanagementsystem", "root", "");
                JOptionPane.showMessageDialog(null, "Connection Established");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Connection Failed: " + e.getMessage());
            }
        }
        return conn;
    }
}

//CREATE TABLE users(
//    id int PRIMARY KEY AUTO_INCREMENT,
//    fullName text,
//    userName varchar(250) UNIQUE,
//    password text,
//    email text,
//    phone text,
//    role text,
//    profileImagePath text
//)

//CREATE TABLE books(
//    id int PRIMARY KEY AUTO_INCREMENT,
//    bookImagePath text,
//    title text,
//    author text,
//    category text,
//    isbn varchar(250) UNIQUE,
//    puplishDate text,
//    copyCount int,
//    pageCount int,
//    puplisher text,
//    language text
//)

//CREATE TABLE BorrowBookDetails(
//    userId int,
//    userName text,
//    userImage text,
//    bookId int,
//    bookTitle text,
//    bookImage text,
//    status text,
//    FOREIGN KEY (userId) REFERENCES users(id),
//    FOREIGN KEY (bookId) REFERENCES books(id),
//    PRIMARY KEY(userId, bookId)
//)

//CREATE TABLE categories(
//    id int PRIMARY KEY AUTO_INCREMENT,
//    name text
//)
