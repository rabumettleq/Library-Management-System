package Controller;

import static Controller.UsersStatisticsController.setTableItems;
import Database.BookDatabaseHandler;
import Database.UserDatabaseHandler;
import static Database.UserDatabaseHandler.Adminscount;
import static Database.UserDatabaseHandler.AllUserscount;
import static Database.UserDatabaseHandler.Librarianscount;
import static Database.UserDatabaseHandler.Userscount;
import static Database.UserDatabaseHandler.getUsersCount;
import Model.Book;
import Model.User;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.UnaryOperator;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import MainPkg.MainClass;
import static MainPkg.MainClass.AdminStage;
import static MainPkg.MainClass.CategoryManagement;
import static MainPkg.MainClass.MainUser;
import static MainPkg.MainClass.SetStageData;
import static MainPkg.MainClass.UserExist;
import static MainPkg.MainClass.UsersStatisticsStage;
import static MainPkg.MainClass.books;
import static MainPkg.MainClass.categories;
import static MainPkg.MainClass.filteredBooks;
import static MainPkg.MainClass.filteredUsers;
import static MainPkg.MainClass.saveImage;
import static MainPkg.MainClass.users;
import javafx.collections.ObservableList;

public class AdminDashbaordController implements Initializable {

// For General Layout
    @FXML private Label SidebarHome;
    @FXML private Label SideBarUserManagements;
    @FXML private Label SideBarBookManagements;
    @FXML private Label SideBarStatistics;
    
    @FXML private AnchorPane AnchorPaneHome;
    @FXML private AnchorPane AnchorPaneUserManagements;
    @FXML private AnchorPane AnchorPaneBookManagements;
    @FXML private AnchorPane AnchorPaneStatistics;
    
    @FXML private ImageView MainUserImage;
    @FXML private Label MainUserFullName;
    @FXML private ImageView logoutIcon;

// For User Managements     
    @FXML private ImageView UserProfileImageView;
    @FXML private Label profilePictureLabelError;
    @FXML private TextField fullNameTf;
    @FXML private Label fullNameLabelError;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private Label roleLabelError;
    @FXML private TextField usernameTf;
    @FXML private Label usernameLabelError;
    @FXML private TextField passwordTf;
    @FXML private Label passwordLabelError;
    @FXML private TextField emailTf;
    @FXML private Label emailLabelError;
    @FXML private TextField phoneTf;
    @FXML private Label phoneLabelError;
    
    // For users table
    @FXML private TableColumn<User, String> fullNameColumn;
    @FXML private TableColumn<User, String> roleColumn;
    @FXML private TableColumn<User, String> userNameColumn;
    @FXML private TableColumn<User, String> passwordColumn;
    @FXML private TableColumn<User, String> emailColumn;
    @FXML private TableColumn<User, String> phoneColumn;
    @FXML private TableColumn<User, ImageView> userImageColumn;
    @FXML private TableView<User> tableViewUser;
    @FXML private ComboBox<String> filterComboBox;
    
// For Book Managements    
    @FXML private ImageView BookImageView;
    @FXML private Label bookImageLabelError;
    @FXML private ComboBox<String> categoryComboBox;
    @FXML private Label categoryLabelError;
    @FXML private ComboBox<String> languageComboBox;
    @FXML private Label languageLabelError;
    @FXML private TextField titleTf;
    @FXML private Label titleLabelError;
    @FXML private TextField authorTf;
    @FXML private Label authorLabelError;
    @FXML private TextField isbnTf;
    @FXML private Label isbnLabelError;
    @FXML private TextField publishDateTf;
    @FXML private Label publishDateLabelError;
    @FXML private TextField pageCountTf;
    @FXML private Label pageCountLabelError;
    @FXML private TextField copyCountTf;
    @FXML private Label copyCountLabelError;
    @FXML private TextField publisherTf;
    @FXML private Label publisherLabelError;
    
    // For books table
    @FXML private ComboBox<String> BookCategoryFilter;
    @FXML private TableView<Book> tableViewBook;
    @FXML private TableColumn<Book, String> titleColumn;
    @FXML private TableColumn<Book, String> authorColumn;
    @FXML private TableColumn<Book, String> categoryColumn;
    @FXML private TableColumn<Book, String> isbnColumn;
    @FXML private TableColumn<Book, String> puplisherColumn;
    @FXML private TableColumn<Book, String> puplishDateColumn;
    @FXML private TableColumn<Book, String> copyCountColumn;
    @FXML private TableColumn<Book, String> pageCountColumn;
    @FXML private TableColumn<Book, String> languageColumn;
    @FXML private TableColumn<Book, ImageView> bookImageColumn;
    @FXML private ImageView AddCategoryImage;
    @FXML private Label welcomeUser;
    
    @FXML private ImageView AllUsersStatisticsImage;
    @FXML private ImageView AdminsStatisticsImage;
    @FXML private ImageView LibrariansStatisticsImage;
    @FXML private ImageView UsersStatisticsImage;
    @FXML private Label AllUsersCount;
    @FXML private Label AdminsCount;
    @FXML private Label LibrariansCount;
    @FXML private Label UsersCount;
// Not FXML Code     
    private String imageName;
    private Image[] profileImage = {null};
    private String bookImageName;
    private Image[] bookImage = {null};     
    UnaryOperator<TextFormatter.Change> filter = change -> {
        if(change.getText().matches("[0-9]*")){
            return change;
        }
        return null;
    };
    TextFormatter<String> textFormatter = new TextFormatter<>(filter);
    TextFormatter<String> textFormatter2 = new TextFormatter<>(filter);
    TextFormatter<String> textFormatter3 = new TextFormatter<>(filter);
    
    public static ObservableList<User> filteredRoleUsers = FXCollections.observableArrayList();
    
    
    
    
// Initialize Method   
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
            // For General Layout
            logoutIcon.setImage(new Image(MainClass.class.getResourceAsStream("/images/log-out.png")));
            SidebarHome.getStyleClass().add("sidebarLabel");
            SideBarUserManagements.getStyleClass().add("sidebarLabel");
            SideBarBookManagements.getStyleClass().add("sidebarLabel");
            SetSelectedSidebar(SidebarHome, AnchorPaneHome);
            
            MainUserImage.imageProperty().bind(
                    Bindings.createObjectBinding(()-> new Image(MainUser.getProfileImagePath()), MainUser.ProfileImagePathProperty())
            );
            
            MainUserFullName.textProperty().bind(MainUser.FullNameProperty());
            
            UserProfileImageView.setImage(new Image(MainClass.class.getResourceAsStream("/images/profilelogo3.png")));
            welcomeUser.textProperty().bind(MainUser.FullNameProperty());
            // For Users Managements Stage
            filterComboBox.getItems().addAll("All","User", "Librarian", "Admin");
            roleComboBox.getItems().addAll("User", "Librarian", "Admin");
            roleComboBox.setValue("Select a Role");
            phoneTf.setTextFormatter(textFormatter);
            // For Users Table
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
            tableViewUser.setItems(users);
            
            
            
            // For Books Managements Stage
            BookImageView.setImage(new Image(MainClass.class.getResourceAsStream("/images/books.png")));
            AddCategoryImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/books.png")));
            languageComboBox.getItems().addAll("En","Ar");
            
            categoryComboBox.getItems().clear();
            categoryComboBox.getItems().addAll(categories);
            BookCategoryFilter.getItems().clear();
            BookCategoryFilter.getItems().add("All");
            BookCategoryFilter.getItems().addAll(categories);
            
            languageComboBox.setValue("Select a Language");
            categoryComboBox.setValue("Select a Category");
            BookCategoryFilter.setValue("Select a Category");
            copyCountTf.setTextFormatter(textFormatter2);
            pageCountTf.setTextFormatter(textFormatter3);
            
            // For Books Table
            bookImageColumn.setCellValueFactory(cellData -> {
                ImageView bookImage = new ImageView(cellData.getValue().getBookImagePath());
                bookImage.setFitWidth(40);
                bookImage.setFitHeight(40);
                return new SimpleObjectProperty<>(bookImage);
            });
            titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
            authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
            categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
            isbnColumn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
            copyCountColumn.setCellValueFactory(new PropertyValueFactory<>("copyCount"));
            puplishDateColumn.setCellValueFactory(new PropertyValueFactory<>("publishDate"));
            pageCountColumn.setCellValueFactory(new PropertyValueFactory<>("pageCount"));
            puplisherColumn.setCellValueFactory(new PropertyValueFactory<>("publisher"));
            languageColumn.setCellValueFactory(new PropertyValueFactory<>("language"));
            tableViewBook.setItems(books);
            
            // For Books Managements Stage
            AllUsersStatisticsImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/profilelogo2.png")));
            AdminsStatisticsImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/person.png")));
            UsersStatisticsImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/avatar1.png")));
            LibrariansStatisticsImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/avatar2.png")));
            
            getUsersCount("All");
            AllUsersCount.textProperty().bind(AllUserscount.asString());
            getUsersCount("Admin");
            AdminsCount.textProperty().bind(Adminscount.asString());
            getUsersCount("Librarian");
            LibrariansCount.textProperty().bind(Librarianscount.asString());
            getUsersCount("User");
            UsersCount.textProperty().bind(Userscount.asString());
            
    }    

// ****** The outside design Functions ******
// ShowSidebarHome Method   
    @FXML
    private void ShowSidebarHome(MouseEvent event) {
        SetSelectedSidebar(SidebarHome, AnchorPaneHome);
    }
    
// ShowSideBarUserManagements Method  
    @FXML
    private void ShowSideBarUserManagements(MouseEvent event) {
        SetSelectedSidebar(SideBarUserManagements, AnchorPaneUserManagements);
    }

// ShowSideBarBookManagements Method  
    @FXML
    private void ShowSideBarBookManagements(MouseEvent event) {
        SetSelectedSidebar(SideBarBookManagements, AnchorPaneBookManagements);
    }

// ShowSideBarStatistics Method
    @FXML
    private void ShowSideBarStatistics(MouseEvent event) {
        SetSelectedSidebar(SideBarStatistics, AnchorPaneStatistics);
    }
    
// SetSelectedSidebar Method      
    public void SetSelectedSidebar(Label selectedLabel, AnchorPane selectedAnchorPane){
        SidebarHome.getStyleClass().remove("selectedLabel");
        SideBarUserManagements.getStyleClass().remove("selectedLabel");
        SideBarBookManagements.getStyleClass().remove("selectedLabel");
        SideBarStatistics.getStyleClass().remove("selectedLabel");
        selectedLabel.getStyleClass().add("selectedLabel");
        
        AnchorPaneHome.setVisible(false);
        AnchorPaneBookManagements.setVisible(false);
        AnchorPaneUserManagements.setVisible(false);
        AnchorPaneStatistics.setVisible(false);
        selectedAnchorPane.setVisible(true);
        
    }

// LogOut Method      
    @FXML
    private void LogOut(MouseEvent event) {
        MainClass.AdminStage.close();
        MainClass.LoginStage.show();
    }


    
// ****** User Managements Functions ******
// UploadUserImageProfile Method  
    @FXML
    private void UploadUserImageProfile(MouseEvent event) {
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(AdminStage);
        if (file != null) {
            profileImage[0] = new Image(file.toURI().toString());
            UserProfileImageView.setImage(profileImage[0]);
            this.imageName = "/images/" + file.getName();
            try {
                saveImage(profileImage[0], file.getName());
            } catch (IOException ex) {
                Logger.getLogger(MainClass.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
    }

// AddUser Method  
    @FXML
    private void AddUser(ActionEvent event) {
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
        if (roleComboBox.getValue().equals("Select a Role")) {
            roleLabelError.setText("Role is Required.");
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
        if (this.imageName == null) {
            profilePictureLabelError.setText("Image is Required.");
            hasError = true;
        }
        if (!hasError) {
            boolean isFoundUser = UserExist(usernameTf.getText(), passwordTf.getText());
            if (!isFoundUser) {
                User newUser = new User(fullNameTf.getText(), usernameTf.getText(), passwordTf.getText(), emailTf.getText(), phoneTf.getText(), roleComboBox.getValue(), this.imageName);
                int userId = UserDatabaseHandler.AddUser(newUser);
                if(userId != -1){
                    newUser.setId(userId);
                }
                users.add(newUser);
                
                
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "User has been Added Successfully!!");
                alert.showAndWait();
                tableViewUser.getSelectionModel().clearSelection();

                fullNameTf.clear();
                usernameTf.clear();
                passwordTf.clear();
                phoneTf.clear();
                emailTf.clear();
                roleComboBox.setValue("Select a Role");
                this.imageName = null;
                UserProfileImageView.setImage(new Image(MainClass.class.getResourceAsStream("/images/profilelogo3.png")));
            } else {
                usernameLabelError.setText("This user IS EXISTS.");
            }
        }
    }

// UpdateUser Method  
    @FXML
    private void UpdateUser(ActionEvent event) {
        fullNameLabelError.setText("");
        usernameLabelError.setText("");
        passwordLabelError.setText("");
        emailLabelError.setText("");
        phoneLabelError.setText("");
        profilePictureLabelError.setText("");
        roleLabelError.setText("");
        User selectedUser = tableViewUser.getSelectionModel().getSelectedItem();
        int indexOfUser = users.indexOf(selectedUser);
        if (selectedUser != null) {
            String selectedUserName = tableViewUser.getSelectionModel().getSelectedItem().getUserName();
            for (User user : users) {
                if (user.getUserName().equals(selectedUserName)) {
                    selectedUser = user;
                    break;
                }
            }
            boolean SameUserFound = false;
            for (User user : users) {
                if (selectedUser.getUserName().equals(usernameTf.getText())) {
                    continue;
                }
                if (user.getUserName().equals(usernameTf.getText())) {
                    SameUserFound = true;
                    break;
                }
            }
            if (!SameUserFound) {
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
                if (roleComboBox.getValue().equals("Select a Role")) {
                    roleLabelError.setText("Role is Required.");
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
                if (this.imageName == null) {
                    profilePictureLabelError.setText("Image is Required.");
                    hasError = true;
                }
                if (!hasError) {
                    selectedUser.setFullName(fullNameTf.getText());
                    selectedUser.setUserName(usernameTf.getText());
                    selectedUser.setPassword(passwordTf.getText());
                    selectedUser.setPhone(phoneTf.getText());
                    selectedUser.setEmail(emailTf.getText());
                    selectedUser.setRole(roleComboBox.getValue());
                    if (this.imageName != null) {
                        selectedUser.setProfileImagePath(this.imageName);
                    }
                    users.set(indexOfUser, selectedUser);
                    UserDatabaseHandler.UpdateUser(selectedUser);
                    Alert alert = new Alert(Alert.AlertType.INFORMATION, "User Updated Successfully!!");
                    alert.showAndWait();
                }

            }
            else{
                Alert alert = new Alert(Alert.AlertType.ERROR, "This userName has been used!!");
                alert.showAndWait();
                }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Please select a user to update!!");
            alert.showAndWait();
        }
    }

// DeleteUser Method  
    @FXML
    private void DeleteUser(ActionEvent event) {
        fullNameLabelError.setText("");
        usernameLabelError.setText("");
        passwordLabelError.setText("");
        emailLabelError.setText("");
        phoneLabelError.setText("");
        profilePictureLabelError.setText("");
        roleLabelError.setText("");
        User selectedUser = tableViewUser.getSelectionModel().getSelectedItem();
        if (selectedUser != null) {
            String selectedUserName = tableViewUser.getSelectionModel().getSelectedItem().getUserName();
            for (User user : users) {
                if (user.getUserName().equals(selectedUserName)) {
                    users.remove(user);
                    UserDatabaseHandler.DeleteUser(user);
                    fullNameTf.clear();
                    usernameTf.clear();
                    passwordTf.clear();
                    phoneTf.clear();
                    emailTf.clear();
                    roleComboBox.setValue("Select a Role");
                    this.imageName = null;
                    UserProfileImageView.setImage(new Image(MainClass.class.getResourceAsStream("/images/profilelogo3.png")));
                    Alert alert = new Alert(Alert.AlertType.INFORMATION, "User deleted SUCCESSFULLY!!");
                    alert.showAndWait();
                    tableViewUser.getSelectionModel().clearSelection();
                    if(selectedUser.equals(MainUser)){
                        AdminStage.close();
                        MainClass.LoginStage.show();
                    }
                    break;
                }
            }
            
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Please select a user to delete!!");
            alert.showAndWait();
        }
    }

// ClearInputs Method  
    @FXML
    private void ClearUserDataFormInputs(ActionEvent event) {
        fullNameLabelError.setText("");
        usernameLabelError.setText("");
        passwordLabelError.setText("");
        emailLabelError.setText("");
        phoneLabelError.setText("");
        profilePictureLabelError.setText("");
        roleLabelError.setText("");
        fullNameTf.clear();
        usernameTf.clear();
        passwordTf.clear();
        phoneTf.clear();
        emailTf.clear();
        roleComboBox.setValue("Select a Role");
        this.imageName = null;
        UserProfileImageView.setImage(new Image(MainClass.class.getResourceAsStream("/images/profilelogo3.png")));
        tableViewUser.getSelectionModel().clearSelection();
    }

// SetSelectedUserToForm Method  
    @FXML
    private void SetSelectedUserToForm(MouseEvent event) {
        fullNameLabelError.setText("");
        usernameLabelError.setText("");
        passwordLabelError.setText("");
        emailLabelError.setText("");
        phoneLabelError.setText("");
        profilePictureLabelError.setText("");
        roleLabelError.setText("");
        User user = tableViewUser.getSelectionModel().getSelectedItem();
        if (user != null) {
            fullNameTf.setText(user.getFullName());
            usernameTf.setText(user.getUserName());
            passwordTf.setText(user.getPassword());
            emailTf.setText(user.getEmail());
            phoneTf.setText(user.getPhone());
            roleComboBox.setValue(user.getRole());
            this.imageName = user.getProfileImagePath();
            profileImage[0] = new Image(MainClass.class.getResourceAsStream(this.imageName));
            UserProfileImageView.setImage(profileImage[0]);

        }
    }

// SetUserRoleFilterTableData Method  
    @FXML
    private void SetUserRoleFilterTableData(ActionEvent event) {
        String selectedRole = filterComboBox.getValue();
        filteredUsers = FXCollections.observableArrayList();
        filteredUsers.clear();
        if(!selectedRole.equals("All")){
            for(User user:users){
                if(selectedRole.equals(user.getRole()))
                    filteredUsers.add(user);
            }
            tableViewUser.setItems(filteredUsers);}
        else{
            tableViewUser.setItems(users);
        }
    }

    
    
// ****** Books Managements Functions ******
// UploadBookImage Method  
    @FXML
    private void UploadBookImage(MouseEvent event) {
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(AdminStage);
        if (file != null) {
            bookImage[0] = new Image(file.toURI().toString());
            BookImageView.setImage(bookImage[0]);
            this.bookImageName = "/images/" + file.getName();
            try {
                saveImage(bookImage[0], file.getName());
            } catch (IOException ex) {
                Logger.getLogger(MainClass.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
    }

// AddBook Method  
    @FXML
    private void AddBook(ActionEvent event) {
        titleLabelError.setText("");
        authorLabelError.setText("");
        categoryLabelError.setText("");
        isbnLabelError.setText("");
        publishDateLabelError.setText("");
        languageLabelError.setText("");
        pageCountLabelError.setText("");
        copyCountLabelError.setText("");
        publisherLabelError.setText("");
        bookImageLabelError.setText("");
        boolean hasError = false;
        if (titleTf.getText().isEmpty()) {
            titleLabelError.setText("Title is Required.");
            hasError = true;
        }
        if (authorTf.getText().isEmpty()) {
            authorLabelError.setText("Author is Required.");
            hasError = true;
        }
        if (categoryComboBox.getValue().equals("Select a Category")) {
            categoryLabelError.setText("Category is Required.");
            hasError = true;
        }
        if (isbnTf.getText().isEmpty()) {
            isbnLabelError.setText("Isbn is Required.");
            hasError = true;
        }
        if (publishDateTf.getText().isEmpty()) {
            publishDateLabelError.setText("Publish Date is Required.");
            hasError = true;
        }
        if (languageComboBox.getValue().equals("Select a Language")) {
            languageLabelError.setText("Language is Required.");
            hasError = true;
        }
        if (pageCountTf.getText().isEmpty()) {
            pageCountLabelError.setText("Page Count is Required.");
            hasError = true;
        }
        if (copyCountTf.getText().isEmpty()) {
            copyCountLabelError.setText("Copy Count is Required.");
            hasError = true;
        }
        if (publisherTf.getText().isEmpty()) {
            publisherLabelError.setText("Publisher is Required.");
            hasError = true;
        }
        if (this.bookImageName == null) {
            bookImageLabelError.setText("Book Image is Required.");
            hasError = true;
        }

        if (!hasError) {
            boolean isFoundBook = MainClass.BookExist(titleTf.getText(), isbnTf.getText());
            if (!isFoundBook) {
                Book newBook = new Book(bookImageName, titleTf.getText(), authorTf.getText(), categoryComboBox.getValue(), isbnTf.getText(), publishDateTf.getText(), Integer.parseInt(copyCountTf.getText()), Integer.parseInt(pageCountTf.getText()),  publisherTf.getText(), languageComboBox.getValue());
                int bookId = BookDatabaseHandler.AddBook(newBook);
                if(bookId != -1){
                    newBook.setId(bookId);
                }
                books.add(newBook);
                
                
//  ------Alert---------
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Book has been Added Successfully!!");
                alert.showAndWait();
                tableViewBook.getSelectionModel().clearSelection();
//   -------Clear Input------
                titleTf.clear();
                authorTf.clear();
                isbnTf.clear();
                publishDateTf.clear();
                categoryComboBox.setValue("Select a Category");
                languageComboBox.setValue("Select a Language");
                pageCountTf.clear();
                copyCountTf.clear();
                publisherTf.clear();
                bookImageName = null;
                BookImageView.setImage(new Image(MainClass.class.getResourceAsStream("/images/books.png")));
            } else {
                isbnLabelError.setText("This Isbn IS EXISTS.");
            }
        }
    }

// UpdateBook Method     
    @FXML
    private void UpdateBook(ActionEvent event) {
        titleLabelError.setText("");
        authorLabelError.setText("");
        categoryLabelError.setText("");
        isbnLabelError.setText("");
        publishDateLabelError.setText("");
        languageLabelError.setText("");
        pageCountLabelError.setText("");
        copyCountLabelError.setText("");
        publisherLabelError.setText("");
        bookImageLabelError.setText("");
        Book selectedBook = tableViewBook.getSelectionModel().getSelectedItem();
        int indexOfBook = books.indexOf(selectedBook);
        if (selectedBook != null) {
            String selectedBookIsbn = tableViewBook.getSelectionModel().getSelectedItem().getIsbn();
                for (Book book:books) {
                    if (book.getIsbn().equals(selectedBookIsbn)) {
                        selectedBook = book;
                        break;
                    }
                }
            boolean SameBookFound = false;
            for (Book book:books) {
                if (selectedBook.getIsbn().equals(isbnTf.getText())) {
                    continue;
                }
                if (book.getIsbn().equals(isbnTf.getText())) {
                    SameBookFound = true;
                    break;
                }
            }

            if (!SameBookFound) {
                boolean hasError = false;
                if (titleTf.getText().isEmpty()) {
                    titleLabelError.setText("Title is Required.");
                    hasError = true;
                }
                if (authorTf.getText().isEmpty()) {
                    authorLabelError.setText("Author is Required.");
                    hasError = true;
                }
                if (categoryComboBox.getValue().isEmpty()) {
                    categoryLabelError.setText("Category is Required.");
                    hasError = true;
                }
                if (isbnTf.getText().isEmpty()) {
                    isbnLabelError.setText("Isbn is Required.");
                    hasError = true;
                }
                if (publishDateTf.getText().isEmpty()) {
                    publishDateLabelError.setText("Publish Date is Required.");
                    hasError = true;
                }
                if (languageComboBox.getValue().isEmpty()) {
                    languageLabelError.setText("Language is Required.");
                    hasError = true;
                }
                if (pageCountTf.getText().isEmpty()) {
                    pageCountLabelError.setText("Page Count is Required.");
                    hasError = true;
                }
                if (copyCountTf.getText().isEmpty()) {
                    copyCountLabelError.setText("Copy Count is Required.");
                    hasError = true;
                }
                if (publisherTf.getText().isEmpty()) {
                    publisherLabelError.setText("Publisher is Required.");
                    hasError = true;
                }
                if (this.bookImageName == null) {
                    bookImageLabelError.setText("Book Image is Required.");
                    hasError = true;
                }

                if (!hasError) {
                    selectedBook.setTitle(titleTf.getText());
                    selectedBook.setAuthor(authorTf.getText());
                    selectedBook.setCategory(categoryComboBox.getValue());        
                    selectedBook.setIsbn(isbnTf.getText());                
                    selectedBook.setPublishDate(publishDateTf.getText());        
                    selectedBook.setCopyCount(Integer.parseInt(copyCountTf.getText()));       
                    selectedBook.setPageCount(Integer.parseInt(pageCountTf.getText()));
                    selectedBook.setPublisher(publisherTf.getText());       
                    selectedBook.setLanguage(languageComboBox.getValue());
                    if (this.bookImageName != null) {
                        selectedBook.setBookImagePath(bookImageName);
                    }
                    books.set(indexOfBook, selectedBook);
                    BookDatabaseHandler.UpdateBook(selectedBook);
                    Alert alert = new Alert(Alert.AlertType.INFORMATION, "Book Info Updated Successfully!!");
                    alert.showAndWait();
                    tableViewBook.refresh();
                }
            }else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "The Book has been added previously!!");
                alert.showAndWait(); }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Please select a book to update!!");
            alert.showAndWait();
        }
    }

// DeleteBook Method  
    @FXML
    private void DeleteBook(ActionEvent event) {
        titleLabelError.setText("");
        authorLabelError.setText("");
        categoryLabelError.setText("");
        isbnLabelError.setText("");
        publishDateLabelError.setText("");
        languageLabelError.setText("");
        pageCountLabelError.setText("");
        copyCountLabelError.setText("");
        publisherLabelError.setText("");
        bookImageLabelError.setText("");
        Book selectedBook = tableViewBook.getSelectionModel().getSelectedItem();
        if (selectedBook != null) {
            String selectedBookIsbn = tableViewBook.getSelectionModel().getSelectedItem().getIsbn();
            for (Book book : books) {
                if (book.getIsbn().equals(selectedBookIsbn)) {
                    books.remove(book);
                    BookDatabaseHandler.DeleteBook(book);
                    titleTf.clear();
                    authorTf.clear();
                    isbnTf.clear();
                    publishDateTf.clear();
                    publisherTf.clear();
                    categoryComboBox.setValue("Select a Category");
                    languageComboBox.setValue("Select a Language");
                    pageCountTf.clear();
                    copyCountTf.clear();
                    this.imageName =null;
                    BookImageView.setImage(new Image(MainClass.class.getResourceAsStream("/images/books.png")));
                    break;
                }
            }
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Book deleted SUCCESSFULLY!!");
            alert.showAndWait();
            tableViewBook.getSelectionModel().clearSelection();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Please select a book to delete!!");
            alert.showAndWait();
        }
    }

// SetBookCategoryFilterTableData Method  
    @FXML
    private void SetBookCategoryFilterTableData(ActionEvent event) {
        String selectedCategory = BookCategoryFilter.getValue();
        filteredBooks = FXCollections.observableArrayList();
        if(!selectedCategory.equals("All")){
            for(Book book : books){
                if(selectedCategory.equals(book.getCategory()))
                    filteredBooks.add(book);
            }
            tableViewBook.setItems(filteredBooks);
        }
        else{
            tableViewBook.setItems(books);
        }
    }

// AddCategory Method  
    @FXML
    private void AddCategory(MouseEvent event) throws IOException {
        Parent categoryDashbaordRoot = FXMLLoader.load(getClass().getResource("/View/CategoryDashboard.fxml"));
        Scene categoryScene = new Scene(categoryDashbaordRoot);
        SetStageData(CategoryManagement, categoryScene, "logo.png", "Category Dashboard", 485, 80);
         
        MainClass.AdminStage.close();
        MainClass.CategoryManagement.show();
        
    }

// ClearBookDataFormInputs Method 
    @FXML
    private void ClearBookDataFormInputs(ActionEvent event) {
        titleLabelError.setText("");
        authorLabelError.setText("");
        categoryLabelError.setText("");
        isbnLabelError.setText("");
        publishDateLabelError.setText("");
        languageLabelError.setText("");
        pageCountLabelError.setText("");
        copyCountLabelError.setText("");
        publisherLabelError.setText("");
        bookImageLabelError.setText("");
        titleTf.clear();
        authorTf.clear();
        categoryComboBox.setValue("Select a Category");
        languageComboBox.setValue("Select a Language");
        isbnTf.clear();
        publishDateTf.clear();
        pageCountTf.clear();
        copyCountTf.clear();
        publisherTf.clear();
        BookImageView.setImage(new Image(MainClass.class.getResourceAsStream("/images/books.png")));
        this.bookImageName = null;
        tableViewBook.getSelectionModel().clearSelection();
    }

// SetSelectedBookToForm Method     
    @FXML
    private void SetSelectedBookToForm(MouseEvent event) {
        titleLabelError.setText("");
        authorLabelError.setText("");
        categoryLabelError.setText("");
        isbnLabelError.setText("");
        publishDateLabelError.setText("");
        languageLabelError.setText("");
        pageCountLabelError.setText("");
        copyCountLabelError.setText("");
        publisherLabelError.setText("");
        bookImageLabelError.setText("");
        Book book = tableViewBook.getSelectionModel().getSelectedItem();
        if (book != null) {
            titleTf.setText(book.getTitle());
            authorTf.setText(book.getAuthor());
            categoryComboBox.setValue(book.getCategory());
            isbnTf.setText(book.getIsbn());
            publishDateTf.setText(book.getPublishDate());
            languageComboBox.setValue(book.getLanguage());
            pageCountTf.setText(String.format("%d", book.getPageCount()));
            copyCountTf.setText(String.format("%d", book.getCopyCount()));
            publisherTf.setText(book.getPublisher());
            this.bookImageName = book.getBookImagePath();
            bookImage[0] = new Image(MainClass.class.getResourceAsStream(this.bookImageName));
            BookImageView.setImage(bookImage[0]);
        }
    }

// ShowProfileDashboard Method 
    @FXML
    private void ShowProfileDashboard(MouseEvent event) throws IOException {
        Parent profileDashboardRoot = FXMLLoader.load(getClass().getResource("/View/ProfileDashboard.fxml"));
        Scene profileScene = new Scene(profileDashboardRoot);
        SetStageData(MainClass.ProfileStage, profileScene, "logo.png", "Profile Dashboard", 485, 30);
         
        MainClass.AdminStage.close();
        MainClass.ProfileStage.show();
        
    }

    @FXML
    private void SideBarLogOut(MouseEvent event) {
        MainClass.AdminStage.close();
        MainClass.LoginStage.show();
    }
    

    @FXML
    private void ShowAllUsersStatistics(MouseEvent event) {
        ShowStatistics("All");
        
    }

    @FXML
    private void ShowAdminsStatistics(MouseEvent event) {
        ShowStatistics("Admin");
    }

    @FXML
    private void ShowLibrariansStatistics(MouseEvent event) {
        ShowStatistics("Librarian");
    }

    @FXML
    private void ShowUsersStatistics(MouseEvent event) {
        ShowStatistics("User");
    }
    
    private void ShowStatistics(String role) {
        try {
            setTableItems(role);
            Parent UsersStatisticsRoot = FXMLLoader.load(getClass().getResource("/View/UsersStatistics.fxml"));
            Scene UsersStatisticsScene = new Scene(UsersStatisticsRoot);
            SetStageData(UsersStatisticsStage, UsersStatisticsScene, "logo.png", "Users Statistics", 280, 60);
            
            AdminStage.close();
            UsersStatisticsStage.show();
        } catch (IOException ex) {
            Logger.getLogger(AdminDashbaordController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
}

