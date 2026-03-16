package MainPkg;

import Database.BookDatabaseHandler;
import Database.BorrowBookDetailsDatabaseHandler;
import Database.CategoriesDatabaseHandler;
import Database.UserDatabaseHandler;
import Model.User;
import Model.Book;
import Model.BorrowBook;
import Model.BorrowBookDetails;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javax.imageio.ImageIO;


public class MainClass extends Application {
    public static Stage LoginStage =new Stage();
    public static Stage RegisterStage =new Stage();
    public static Stage AdminStage =new Stage();
    public static Stage UserStage =new Stage();
    public static Stage LibrarianStage =new Stage();
    public static Stage ProfileStage = new Stage();
    public static Stage CategoryManagement = new Stage();
    public static Stage UsersStatisticsStage = new Stage();
    public static Stage BorrowedBooksStatisticsStage = new Stage();
    public static Stage BooksStatisticsStage = new Stage();
    
    public static ObservableList<User> users = FXCollections.observableArrayList();
    public static ObservableList<Book> books = FXCollections.observableArrayList();
    public static ObservableList<User> filteredUsers;
    public static ObservableList<Book> filteredBooks;
    public static ObservableList<String> categories = FXCollections.observableArrayList();
    public static ObservableList<BorrowBook> borrowBooks = FXCollections.observableArrayList();
    public static ObservableList<BorrowBookDetails> borrowBooksDetails = FXCollections.observableArrayList();
    
    public static String imageName = null;
    public static Image[] profileImage = {null};
    public static String bookImageName = null;
    public static Image[] bookImage = {null};
    
    public static User MainUser = null;
    
    @Override
    public void start(Stage primaryStage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/View/Login.fxml"));
        Scene loginScene = new Scene(root);
        SetStageData(LoginStage, loginScene, "logo.png", "Login", 520, 75);
        LoginStage.show();

        users.setAll(UserDatabaseHandler.getUserData());
        books.setAll(BookDatabaseHandler.getBookData());
        borrowBooksDetails.setAll(BorrowBookDetailsDatabaseHandler.getBorrowBookDetailsData());
        categories.setAll(CategoriesDatabaseHandler.getCategoriesData());
    }




// ******* Helper Methods ********    
// SetStageData Method 
    public static void SetStageData(Stage s, Scene sc, String logo, String title, int sx, int sy) {
        s.setScene(sc);
        s.setTitle(title);
        s.setY(sy);
        s.setX(sx);
        SetStageImageIcon(s, logo);
        s.setResizable(false);
    }
// SetStageImageIcon Method 
    public static void SetStageImageIcon(Stage s, String logo) {
        s.getIcons().add(new Image(MainClass.class.getResourceAsStream("/images/" + logo)));
    }   
// validateUser Method     
    public static User validateUser(String userName, String password) {
        for (User user : users) {
            if (user.getUserName().equals(userName) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }    
// SaveImage Method   
    public static void saveImage(Image img, String name) throws IOException {
        String projectPath = System.getProperty("user.dir");
        String imagesFolderPath = projectPath + "/src/images";
        File imageFolder = new File(imagesFolderPath);
        if (!imageFolder.exists()) {
            imageFolder.mkdir();
        }
        String fullFilePath =  imagesFolderPath + "/" + name;
        File file = new File(fullFilePath);
        BufferedImage BI = SwingFXUtils.fromFXImage(img, null);
        ImageIO.write(BI, "png", file);
    }    
// UserExist Method     
    public static boolean UserExist(String userName, String password) {
        boolean userFound = false;
        for (User user : users) {
            if ((user.getUserName().equals(userName) && user.getPassword().equals(password)) || user.getUserName().equals(userName)) {
                userFound = true;
            }
        }
        return userFound;
    }
// BookExist Method     
    public static boolean BookExist(String title, String isbn) {
        boolean bookFound = false;
        for (Book book : books) {
            if ((book.getTitle().equals(title) && book.getIsbn().equals(isbn)) ||  book.getIsbn().equals(isbn)) {
                bookFound = true;
            }
        }
        return bookFound;
    }     

    
    public static void main(String[] args) {
        launch(args);
    }
    
}
