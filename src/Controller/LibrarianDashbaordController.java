package Controller;

import static Controller.BorrowedBooksStatisticsController.setTableItems;
import static Controller.UserDashbaordController.getSelectedBook;
import Database.BookDatabaseHandler;
import Database.BorrowBookDetailsDatabaseHandler;
import static Database.BorrowBookDetailsDatabaseHandler.AllBorrowedcount;
import static Database.BorrowBookDetailsDatabaseHandler.Approvedcount;
import static Database.BorrowBookDetailsDatabaseHandler.Pendingcount;
import static Database.BorrowBookDetailsDatabaseHandler.getBorrowedBooksCount;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import MainPkg.MainClass;
import static MainPkg.MainClass.BooksStatisticsStage;
import static MainPkg.MainClass.BorrowedBooksStatisticsStage;
import static MainPkg.MainClass.LibrarianStage;
import static MainPkg.MainClass.MainUser;
import static MainPkg.MainClass.SetStageData;
import static MainPkg.MainClass.books;
import static MainPkg.MainClass.borrowBooksDetails;
import Model.Book;
import Model.BorrowBookDetails;
import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;

public class LibrarianDashbaordController implements Initializable {

    @FXML private Label SidebarHome;
    @FXML private Label SideBarBorrowedBooksManagement;
    @FXML private Label SideBarStatistics;
    
    @FXML private AnchorPane AnchorPaneHome;
    @FXML private AnchorPane AnchorPaneBorrowedBooksManagement;
    @FXML private AnchorPane AnchorPaneStatistics;
    
    @FXML private ImageView MainUserImage;
    @FXML private Label MainUserFullName;
    @FXML private ImageView logoutIcon;
    @FXML private Label welcomeUser;
    
    @FXML private ComboBox<String> borrowStatusFilter;
    @FXML private TableView<BorrowBookDetails> tableViewBorrowedBooksManagements;
    @FXML private TableColumn<BorrowBookDetails, Integer> userIdColumn;
    @FXML private TableColumn<BorrowBookDetails, String> userNameColumn;
    @FXML private TableColumn<BorrowBookDetails, ImageView> userImageColumn;
    @FXML private TableColumn<BorrowBookDetails, Integer> bookIdColumn;
    @FXML private TableColumn<BorrowBookDetails, String> bookTitleColumn;
    @FXML private TableColumn<BorrowBookDetails, ImageView> bookImageColumn;
    @FXML private TableColumn<BorrowBookDetails, Label> borrowStatusColumn;
    @FXML private TableColumn<BorrowBookDetails, HBox> actionColumn;
    
    @FXML private ImageView AllBooksStatisticsImage;
    @FXML private Label AllBooksCount;
    @FXML private ImageView AllBorrowedBooksStatisticsImage;
    @FXML private Label AllBorrowedBooksCount;
    @FXML private ImageView PendingBooksStatisticsImage;
    @FXML private Label PendingBooksCount;
    @FXML private ImageView ApprovedBooksStatisticsImage;
    @FXML private Label ApprovedBooksCount;
    
    public static ObservableList<BorrowBookDetails> filteredStatusBorrowBooks = FXCollections.observableArrayList();
    public static ObservableList<Book> filteredBooksStatistics = FXCollections.observableArrayList(books);
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
            logoutIcon.setImage(new Image(MainClass.class.getResourceAsStream("/images/log-out.png")));
            SidebarHome.getStyleClass().add("sidebarLabel");
            SideBarBorrowedBooksManagement.getStyleClass().add("sidebarLabel");
            SideBarStatistics.getStyleClass().add("sidebarLabel");
            SetSelectedSidebar(SidebarHome, AnchorPaneHome);
            
            MainUserImage.imageProperty().bind(
                    Bindings.createObjectBinding(()-> new Image(MainUser.getProfileImagePath()), MainUser.ProfileImagePathProperty())
            );
            
            MainUserFullName.textProperty().bind(MainUser.FullNameProperty());
            welcomeUser.textProperty().bind(MainUser.FullNameProperty());
            
            borrowStatusFilter.getItems().addAll("All","Pending","Approved");
            
            userIdColumn.setCellValueFactory(new PropertyValueFactory<>("userId"));
            userNameColumn.setCellValueFactory(new PropertyValueFactory<>("userName"));
            bookIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookId"));
            bookTitleColumn.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
            
            userImageColumn.setCellValueFactory(cellData -> {
                ImageView userImage = new ImageView(cellData.getValue().getUserImage());
                userImage.setFitWidth(60);
                userImage.setFitHeight(50);
                return new SimpleObjectProperty<>(userImage);
            });
            bookImageColumn.setCellValueFactory(cellData -> {
                ImageView bookImage = new ImageView(cellData.getValue().getBookImage());
                bookImage.setFitWidth(60);
                bookImage.setFitHeight(50);
                return new SimpleObjectProperty<>(bookImage);
            });
            borrowStatusColumn.setCellValueFactory(cellData -> {
                String statusText = cellData.getValue().getStatus();
                Label borrowBookStatus = new Label(statusText);
                borrowBookStatus.setAlignment(Pos.CENTER);
                borrowBookStatus.getStyleClass().removeAll("Pending_BorrowBookStatus", "Approved_BorrowBookStatus");
                if(statusText.equals("Pending")){
                    borrowBookStatus.getStyleClass().add("Pending_BorrowBookStatus");
                }
                if(statusText.equals("Approved")){
                    borrowBookStatus.getStyleClass().add("Approved_BorrowBookStatus");
                }
                return new SimpleObjectProperty<>(borrowBookStatus);
            });
            actionColumn.setCellValueFactory(cellData -> {
                HBox hb= new HBox(15);
                hb.setAlignment(Pos.CENTER);
                String statusText = cellData.getValue().getStatus();
                if(statusText.equals("Pending")){
                    Button approveBtn = new Button("Approve");
                    Button rejectBtn = new Button("Reject");
                    approveBtn.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-size: 14px;");
                    rejectBtn.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-size: 14px;");
                    BorrowBookDetails bbd = cellData.getValue();
                    approveBtn.setOnAction(e->{
                        Book b = getSelectedBook(bbd.getBookId());
                        int indexOfBook = books.indexOf(b);
                        int copyCount = b.getCopyCount();
                        int indexOfBbd = borrowBooksDetails.indexOf(bbd);
                        if(copyCount > 0){
                            bbd.setStatus("Approved");
                            borrowBooksDetails.set(indexOfBbd, bbd);
                            b.setCopyCount(copyCount-1);
                            books.set(indexOfBook, b);
                            bbd.setDeliverDate(LocalDate.now().plusDays(30).toString());
                            BookDatabaseHandler.UpdateCopyCountOfBook(b);
                            BorrowBookDetailsDatabaseHandler.UpdateStatusOfBorrowBookDetails(bbd);
                        }else{
                            Alert alert = new Alert(Alert.AlertType.ERROR, "No Enough Copies Of This Book :(");
                            alert.showAndWait();
                        }
                    });
                    rejectBtn.setOnAction(e->{
                        borrowBooksDetails.remove(bbd);
                        BorrowBookDetailsDatabaseHandler.DeleteBorrowBookDetails(bbd);
                    });
                    hb.getChildren().addAll(approveBtn, rejectBtn);
                }
                if(statusText.equals("Approved")){
                    Button approvedBookBtn = new Button("Approved Book");
                    approvedBookBtn.setStyle("-fx-background-color: #970180; -fx-text-fill: white; -fx-font-size: 15px;");
                    approvedBookBtn.setDisable(true);
                    hb.getChildren().add(approvedBookBtn);
                }
                
                return new SimpleObjectProperty<>(hb);
            });
            tableViewBorrowedBooksManagements.setItems(borrowBooksDetails);
            
            // For Books Managements Stage
            AllBooksStatisticsImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/books.png")));
            AllBorrowedBooksStatisticsImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/book2.png")));
            PendingBooksStatisticsImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/book2.png")));
            ApprovedBooksStatisticsImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/book2.png")));
            
            AllBooksCount.setText(books.size()+"");
            
            getBorrowedBooksCount("All");
            AllBorrowedBooksCount.textProperty().bind(AllBorrowedcount.asString());
            getBorrowedBooksCount("Pending");
            PendingBooksCount.textProperty().bind(Pendingcount.asString());
            getBorrowedBooksCount("Approved");
            ApprovedBooksCount.textProperty().bind(Approvedcount.asString());
            
    }    

    @FXML
    private void ShowSidebarHome(MouseEvent event) {
        SetSelectedSidebar(SidebarHome, AnchorPaneHome);
    }
    @FXML
    private void ShowSideBarBorrowedBooksManagement(MouseEvent event) {
        SetSelectedSidebar(SideBarBorrowedBooksManagement, AnchorPaneBorrowedBooksManagement);
    }
    @FXML
    private void ShowSideBarStatistics(MouseEvent event) {
        SetSelectedSidebar(SideBarStatistics, AnchorPaneStatistics);
    }
    
    public void SetSelectedSidebar(Label selectedLabel, AnchorPane selectedAnchorPane){
        SidebarHome.getStyleClass().remove("selectedLabel");
        SideBarBorrowedBooksManagement.getStyleClass().remove("selectedLabel");
        SideBarStatistics.getStyleClass().remove("selectedLabel");
        selectedLabel.getStyleClass().add("selectedLabel");
        AnchorPaneHome.setVisible(false);
        AnchorPaneBorrowedBooksManagement.setVisible(false);
        AnchorPaneStatistics.setVisible(false);
        selectedAnchorPane.setVisible(true);
        
    }

    @FXML
    private void LogOut(MouseEvent event) {
        MainClass.LibrarianStage.close();
        MainClass.LoginStage.show();
    }

    @FXML
    private void EditProfile(MouseEvent event) throws IOException {
        Parent profileDashboardRoot = FXMLLoader.load(getClass().getResource("/View/ProfileDashboard.fxml"));
        Scene profileScene = new Scene(profileDashboardRoot);
        SetStageData(MainClass.ProfileStage, profileScene, "logo.png", "Profile Dashboard", 485, 30);
         
        MainClass.LibrarianStage.close();
        MainClass.ProfileStage.show();
    }

    @FXML
    private void setBorrowStatusFilterTableData(ActionEvent event) {
        String selectedStatus = borrowStatusFilter.getValue();
        ObservableList<BorrowBookDetails> filteredStatus = FXCollections.observableArrayList();
        if(!selectedStatus.equals("All")){
            for(BorrowBookDetails bbd:borrowBooksDetails){
                if(selectedStatus.equals(bbd.getStatus()))
                    filteredStatus.add(bbd);
            }
            tableViewBorrowedBooksManagements.setItems(filteredStatus);
        }
        else{
            tableViewBorrowedBooksManagements.setItems(borrowBooksDetails);
        }
//        filteredStatus.clear();
//        for(BorrowBookDetails bbd:borrowBooksDetails){
//            if(selectedStatus.equals("All")){
//                filteredStatus.add(bbd);
//                continue;
//            }
//            if(selectedStatus.equals(bbd.getStatus())){
//                filteredStatus.add(bbd);
//            }
//        }
//        tableViewBorrowedBooksManagements.setItems(filteredStatus);
    }

    @FXML
    private void SideBarLogOut(MouseEvent event) {
        MainClass.LibrarianStage.close();
        MainClass.LoginStage.show();
    }


    @FXML
    private void ShowAllBorrowedBooksStatistics(MouseEvent event) {
        ShowStatistics("All");
    }

    @FXML
    private void ShowPendingBooksStatistics(MouseEvent event) {
       ShowStatistics("Pending");
    }

    @FXML
    private void ShowApprovedBooksStatistics(MouseEvent event) {
        ShowStatistics("Approved");
    }

   
   
   private void ShowStatistics(String status) {
        try {
            setTableItems(status);
            Parent BorrowedBooksStatisticsRoot = FXMLLoader.load(getClass().getResource("/View/BorrowedBooksStatistics.fxml"));
            Scene BorrowedBooksStatisticsScene = new Scene(BorrowedBooksStatisticsRoot);
            SetStageData(BorrowedBooksStatisticsStage, BorrowedBooksStatisticsScene, "logo.png", "Borrowed Books Statistics", 280, 60);
            LibrarianStage.close();
            BorrowedBooksStatisticsStage.show();
        } catch (IOException ex) {
            Logger.getLogger(AdminDashbaordController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    @FXML
    private void ShowAllBooksStatistics(MouseEvent event) {
        try {
            Parent BooksStatisticsRoot = FXMLLoader.load(getClass().getResource("/View/BooksStatistics.fxml"));
            Scene BooksStatisticsScene = new Scene(BooksStatisticsRoot);
            SetStageData(BooksStatisticsStage, BooksStatisticsScene, "logo.png", "Books Statistics", 280, 60);
            LibrarianStage.close();
            BooksStatisticsStage.show();
        } catch (IOException ex) {
            Logger.getLogger(LibrarianDashbaordController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
