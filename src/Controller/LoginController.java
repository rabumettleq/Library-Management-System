package Controller;

import Model.Book;
import Model.User;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import MainPkg.MainClass;
import static MainPkg.MainClass.AdminStage;
import static MainPkg.MainClass.LibrarianStage;
import static MainPkg.MainClass.SetStageData;
import static MainPkg.MainClass.UserStage;

public class LoginController implements Initializable {
    
    @FXML private PasswordField passwordPf;
    @FXML private TextField userNameTf;  
    @FXML private Label UserNameLabelError;
    @FXML private Label PasswordLabelError;
    @FXML private ImageView LogInImage;
        
    @FXML
    void loginBtn(ActionEvent event) throws IOException {
        UserNameLabelError.setText("");
        PasswordLabelError.setText("");
        String username = userNameTf.getText();
        String password = passwordPf.getText();
        User user = MainClass.validateUser(username, password);
        if (user == null) {
            if (username.isEmpty()) {
                UserNameLabelError.setText("UserName is Required");
            } else if (password.isEmpty()) {
                PasswordLabelError.setText("Password is Required");
            } else {
                UserNameLabelError.setText("Invalid UserName or Password");
            }
        } else {
            MainClass.MainUser =user;
            if(user.getRole().equals("Admin")) {
                Parent AdminDashbaordRoot = FXMLLoader.load(getClass().getResource("/View/AdminDashboard.fxml"));
                Scene AdminScene = new Scene(AdminDashbaordRoot);
                SetStageData(AdminStage, AdminScene, "logo.png", "Admin Dashboard", 10, 10);
                MainClass.LoginStage.hide();
                MainClass.AdminStage.show();
                
            } else if (user.getRole().equals("Librarian")) {
                Parent LibrarianDashbaordRoot = FXMLLoader.load(getClass().getResource("/View/LibrarianDashboard.fxml"));
                Scene LibrarianScene = new Scene(LibrarianDashbaordRoot);
                SetStageData(LibrarianStage, LibrarianScene, "logo.png", "Librarian Dashboard", 15, 25);
                MainClass.LoginStage.hide();
                MainClass.LibrarianStage.show();
            } else {
                Parent UserDashbaordRoot = FXMLLoader.load(getClass().getResource("/View/UserDashboard.fxml"));
                Scene UserScene = new Scene(UserDashbaordRoot);
                SetStageData(UserStage, UserScene, "logo.png", "User Dashboard", 15, 25);
                MainClass.LoginStage.hide();
                MainClass.UserStage.show();
            }
            userNameTf.clear();
            passwordPf.clear();
        }
    }

    @FXML
    void registerBtn(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/View/Register.fxml"));
        Scene registerScene = new Scene(root);
        MainClass.SetStageData(MainClass.RegisterStage, registerScene, "logo.png", "Register", 485, 30);
        MainClass.RegisterStage.show();
        MainClass.LoginStage.hide();
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        LogInImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/person.png")));

//        MainClass.books.add(new Book(1,"/images/harry.png", "Harry Potter", "Kevin", "Art", "111", "11/12/2020", 2, 100, "Saam", "Ar"));
//        MainClass.books.add(new Book(2,"/images/miraculus.png", "Miraculus", "Kevin", "Learn", "222", "11/12/2020", 2, 100, "Saam", "En"));
//        MainClass.books.add(new Book(3,"/images/harry2.png", "Harry Potter2", "Kevin", "Learn", "333", "11/12/2020", 2, 100, "Saam", "Ar"));
//        MainClass.books.add(new Book(4,"/images/TheLostOnes.png", "The Lost Ones", "Kevin", "Art", "444", "11/12/2020", 2, 100, "Saam", "En"));
//        
    }    
    
}
