package Controller;

import Database.UserDatabaseHandler;
import Model.User;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.UnaryOperator;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import MainPkg.MainClass;
public class RegisterController implements Initializable {
    
    
    @FXML private Label emailLabelError;
    @FXML private TextField emailTf;
    @FXML private Label fullNameLabelError;
    @FXML private TextField fullNameTf;
    @FXML private Label passwordLabelError;
    @FXML private PasswordField passwordPf;
    @FXML private Label phoneLabelError;
    @FXML private TextField phoneTf;
    @FXML private Label profilePictureLabelError;
    @FXML private Label roleLabelError;
    @FXML private Label usernameLabelError;
    @FXML private TextField usernameTf;
    @FXML private ImageView UserProfileImageView;
    @FXML private ComboBox<String> roleComboBox;
    private String imageName;
    
    UnaryOperator<TextFormatter.Change> filter = change -> {
        if(change.getText().matches("[0-9]*")){
            return change;
        }
        return null;
    };
    TextFormatter<String> textFormatter = new TextFormatter<>(filter);
    

    @FXML
    void UploadUserImageProfile(MouseEvent event) {
        Image [] profileImage ={null};
        FileChooser fileChooser = new FileChooser();
            File file = fileChooser.showOpenDialog(MainClass.RegisterStage);
            if (file != null) {
                profileImage[0] = new Image(file.toURI().toString());
                UserProfileImageView.setImage(profileImage[0]);
                this.imageName = "/images/" + file.getName();
                try {
                    MainClass.saveImage(profileImage[0], file.getName());
                } catch (IOException ex) {
                    Logger.getLogger(MainClass.class.getName()).log(Level.SEVERE, null, ex);
                }

            }
    }

    @FXML
    void ShowLoginPage(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/View/Login.fxml"));
        Scene loginScene = new Scene(root);
        MainClass.SetStageData(MainClass.LoginStage, loginScene, "logo.png", "Register", 520, 80);
        MainClass.LoginStage.show();
        MainClass.RegisterStage.hide();
    }

    @FXML
    void Register(ActionEvent event) {
        fullNameLabelError.setText("");
        usernameLabelError.setText("");
        passwordLabelError.setText("");
        emailLabelError.setText("");
        phoneLabelError.setText("");
        profilePictureLabelError.setText("");
        boolean hasError = false;
        if (fullNameTf.getText().isEmpty()) {
            fullNameLabelError.setText("Full Name is Required.");
            hasError = true;
        }
        if (usernameTf.getText().isEmpty()) {
            usernameLabelError.setText("User Name is Required.");
            hasError = true;
        }
        if (passwordPf.getText().isEmpty()) {
            passwordLabelError.setText("Password is Required.");
            hasError = true;
        }
        if (emailTf.getText().isEmpty()) {
            emailLabelError.setText("Email is Required.");
            hasError = true;
        }
        if (phoneTf.getText().isEmpty()) {
            phoneLabelError.setText("Phone is Required.");
            hasError = true;
        }
        if (this.imageName==null) {
            profilePictureLabelError.setText("Image is Required.");
            hasError = true;
        }
        if (!hasError) {
            boolean isFoundUser = MainClass.UserExist(usernameTf.getText(), passwordPf.getText());
            if (!isFoundUser) {
                User newUser = new User(fullNameTf.getText(), usernameTf.getText(), passwordPf.getText(), emailTf.getText(), phoneTf.getText(), roleComboBox.getValue(), this.imageName);
                MainClass.users.add(newUser);
                UserDatabaseHandler.AddUser(newUser);
//  ------Alert---------
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "User has been REGISTERED Successfully!!");
                alert.showAndWait();
//   -------Clear Input------
                fullNameTf.clear();
                usernameTf.clear();
                passwordPf.clear();
                phoneTf.clear();
                emailTf.clear();
                this.imageName = null;
                UserProfileImageView.setImage(new Image(MainClass.class.getResourceAsStream("/images/profile-logo.png")));
                MainClass.LoginStage.show();
                MainClass.RegisterStage.hide();
            } else {
                usernameLabelError.setText("User with this userName & Password IS ALREADY EXISTS.");
            }
        }
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        roleComboBox.getItems().addAll("User", "Librarian", "Admin");
        roleComboBox.setValue("User");
        roleComboBox.setDisable(true);
        phoneTf.setTextFormatter(textFormatter);
        UserProfileImageView.setImage(new Image(MainClass.class.getResourceAsStream("/images/profilelogo3.png")));
        
    }    
    
}
