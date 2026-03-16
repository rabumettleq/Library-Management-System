package Controller;

import static Controller.AdminDashbaordController.filteredRoleUsers;
import MainPkg.MainClass;
import static MainPkg.MainClass.AdminStage;
import static MainPkg.MainClass.UsersStatisticsStage;
import static MainPkg.MainClass.users;
import Model.User;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
public class UsersStatisticsController implements Initializable {

    @FXML private ImageView logoutIcon;
    @FXML private TableColumn<User, String> fullNameColumn;
    @FXML private TableColumn<User, String> roleColumn;
    @FXML private TableColumn<User, String> userNameColumn;
    @FXML private TableColumn<User, String> passwordColumn;
    @FXML private TableColumn<User, String> emailColumn;
    @FXML private TableColumn<User, String> phoneColumn;
    @FXML private TableColumn<User, ImageView> userImageColumn;
    @FXML private TableView<User> tableViewUserStatistics;
    @FXML private TextField FilterSearchTf;
   
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        logoutIcon.setImage(new Image(MainClass.class.getResourceAsStream("/images/log-out.png")));
        fullNameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("userName"));
        passwordColumn.setCellValueFactory(new PropertyValueFactory<>("password"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        userImageColumn.setCellValueFactory(cellData -> {
            ImageView userImage = new ImageView(cellData.getValue().getProfileImagePath());
            userImage.setFitWidth(60);
            userImage.setFitHeight(50);
            return new SimpleObjectProperty<>(userImage);
        });
        tableViewUserStatistics.setItems(filteredRoleUsers);
    }    

    @FXML
    private void LogOut(MouseEvent event) {
        UsersStatisticsStage.close();
        AdminStage.show();
    }

    @FXML
    private void Clear(ActionEvent event) {
        FilterSearchTf.clear();
    }
    
    public void filterTableView(String searchText){
        ObservableList<User> tempFilteredRoleUsers = FXCollections.observableArrayList(filteredRoleUsers);
        if (searchText == null || searchText.isEmpty()){
            tableViewUserStatistics.setItems(tempFilteredRoleUsers);
            return;
        }
        ObservableList<User> filteredSearchUsers= FXCollections.observableArrayList();
        String filter = searchText.toLowerCase();
        for(User user:tempFilteredRoleUsers){
            if( user.getFullName().toLowerCase().contains(filter) || 
                user.getEmail().toLowerCase().contains(filter) ||
                user.getPassword().toLowerCase().contains(filter) ||
                user.getPhone().toLowerCase().contains(filter) ||
                user.getRole().toLowerCase().contains(filter) ||
                user.getUserName().toLowerCase().contains(filter) ){
                filteredSearchUsers.add(user);
            }
        }
        tableViewUserStatistics.setItems(filteredSearchUsers);
    }

    @FXML
    private void searchInTable(KeyEvent event) {
        filterTableView(FilterSearchTf.textProperty().getValue());
    }

    public static void setTableItems(String role){
        filteredRoleUsers.clear();
        for(User user :users){
            if(role.equals("All")|| user.getRole().equals(role)){
                filteredRoleUsers.add(user);}
        }
        
    }
}
