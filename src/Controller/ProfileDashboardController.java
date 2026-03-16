package Controller;

import Database.UserDatabaseHandler;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.UnaryOperator;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import MainPkg.MainClass;
import static MainPkg.MainClass.MainUser;
import static MainPkg.MainClass.UserExist;
import static MainPkg.MainClass.users;

public class ProfileDashboardController implements Initializable {
    
    
    @FXML private Label emailLabelError;
    @FXML private TextField emailTf;
    @FXML private Label fullNameLabelError;
    @FXML private TextField fullNameTf;
    @FXML private Label passwordLabelError;
    @FXML private Label phoneLabelError;
    @FXML private TextField phoneTf;
    @FXML private Label profilePictureLabelError;
    @FXML private Label roleLabelError;
    @FXML private Label usernameLabelError;
    @FXML private TextField usernameTf;
    @FXML private ImageView UserProfileImageView;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private TextField passwordTf;
    private String imageName;
    private Image[] profileImage ={null};
    UnaryOperator<TextFormatter.Change> filter = change -> {
        if(change.getText().matches("[0-9]*")){
            return change;
        }
        return null;
    };
    TextFormatter<String> textFormatter = new TextFormatter<>(filter);
    
       
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        roleComboBox.getItems().addAll("User", "Librarian", "Admin");
        roleComboBox.setDisable(true);
        phoneTf.setTextFormatter(textFormatter);
        if(MainUser != null){
            imageName = MainUser.getProfileImagePath();
            profileImage[0] =  new Image(MainClass.MainUser.getProfileImagePath());
            UserProfileImageView.setImage(profileImage[0]);
            fullNameTf.setText(MainUser.getFullName());
            usernameTf.setText(MainUser.getUserName());
            passwordTf.setText(MainUser.getPassword());
            phoneTf.setText(MainUser.getPhone());
            emailTf.setText(MainUser.getEmail());
            roleComboBox.setValue(MainUser.getRole());
        }
    }       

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
    private void UpdateProfile(ActionEvent event) {
        fullNameLabelError.setText("");
        usernameLabelError.setText("");
        passwordLabelError.setText("");
        emailLabelError.setText("");
        phoneLabelError.setText("");
        profilePictureLabelError.setText("");
        roleLabelError.setText("");
        boolean hasError = false;
        if (fullNameTf.getText().isEmpty()) {
            fullNameLabelError.setText("Full Name is Required.");
            hasError = true;
        }
        if (usernameTf.getText().isEmpty()) {
            usernameLabelError.setText("User Name is Required.");
            hasError = true;
        }
        if (passwordTf.getText().isEmpty()) {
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
            if(UserExist(usernameTf.getText(), passwordTf.getText()) && (!usernameTf.getText().equals(MainUser.getUserName()))){
                usernameLabelError.setText("User with this userName IS ALREADY EXISTS.");
            }
            else{
                int indexOfUser = users.indexOf(MainUser); 
                MainUser.setFullName(fullNameTf.getText());
                MainUser.setEmail(emailTf.getText());
                MainUser.setPassword(passwordTf.getText());
                MainUser.setPhone(phoneTf.getText());
                MainUser.setProfileImagePath(this.imageName);
                MainUser.setRole(roleComboBox.getValue());
                MainUser.setUserName(usernameTf.getText());
                users.set(indexOfUser, MainUser);
                UserDatabaseHandler.UpdateUser(MainUser);
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "User has been updated Successfully!!");
                alert.showAndWait();
            }
        }
        
    }

    @FXML
    private void Exit(ActionEvent event) {
        MainClass.ProfileStage.close();
        if(MainUser.getRole().equals("User"))
            MainClass.UserStage.show();
        else if(MainUser.getRole().equals("Admin"))
            MainClass.AdminStage.show();
        else 
            MainClass.LibrarianStage.show();
    }
    
}
