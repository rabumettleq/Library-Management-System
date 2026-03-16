package Controller;

import static Controller.LibrarianDashbaordController.filteredStatusBorrowBooks;
import MainPkg.MainClass;
import static MainPkg.MainClass.BorrowedBooksStatisticsStage;
import static MainPkg.MainClass.LibrarianStage;
import static MainPkg.MainClass.borrowBooksDetails;
import Model.BorrowBookDetails;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class BorrowedBooksStatisticsController implements Initializable {

    @FXML private ImageView logoutIcon;
    @FXML private TableView<BorrowBookDetails> tableViewBorrowedBooksManagements;
    @FXML private TableColumn<BorrowBookDetails, Integer> userIdColumn;
    @FXML private TableColumn<BorrowBookDetails, String> userNameColumn;
    @FXML private TableColumn<BorrowBookDetails, ImageView> userImageColumn;
    @FXML private TableColumn<BorrowBookDetails, Integer> bookIdColumn;
    @FXML private TableColumn<BorrowBookDetails, String> bookTitleColumn;
    @FXML private TableColumn<BorrowBookDetails, ImageView> bookImageColumn;
    @FXML private TableColumn<BorrowBookDetails, Label> borrowStatusColumn;
    @FXML private TextField FilterSearchTf;
    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        logoutIcon.setImage(new Image(MainClass.class.getResourceAsStream("/images/log-out.png")));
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
        
        tableViewBorrowedBooksManagements.setItems(filteredStatusBorrowBooks);
    }    

    @FXML 
    private void LogOut(MouseEvent event) {
        BorrowedBooksStatisticsStage.close();
        LibrarianStage.show();
    }
    
    @FXML
    private void Clear(ActionEvent event) {
        FilterSearchTf.clear();
    }
    
    @FXML
    private void searchInTable(KeyEvent event) {
        filterTableView(FilterSearchTf.textProperty().getValue());
    }

    private void filterTableView(String searchText){
        ObservableList<BorrowBookDetails> tempFilteredStatusBorrowBooks = FXCollections.observableArrayList(filteredStatusBorrowBooks);

        if (searchText == null || searchText.isEmpty()){
            tableViewBorrowedBooksManagements.setItems(tempFilteredStatusBorrowBooks);
            return;
        }
        ObservableList<BorrowBookDetails> filteredSearchBorrowBookDetails = FXCollections.observableArrayList();
        String filter = searchText.toLowerCase();
        for(BorrowBookDetails bbd:tempFilteredStatusBorrowBooks){
            if(String.valueOf(bbd.getBookId()).toLowerCase().contains(filter) || 
                bbd.getBookTitle().toLowerCase().contains(filter) ||
                bbd.getStatus().toLowerCase().contains(filter) ||
                String.valueOf(bbd.getUserId()).toLowerCase().contains(filter) ||
                bbd.getUserName().toLowerCase().contains(filter)){
                filteredSearchBorrowBookDetails.add(bbd);
            }
        }
        tableViewBorrowedBooksManagements.setItems(filteredSearchBorrowBookDetails);
    }
    
    public static void setTableItems(String status){
        filteredStatusBorrowBooks.clear();
        for(BorrowBookDetails bbd :borrowBooksDetails){
            if(status.equals("All") || bbd.getStatus().equals(status)){
                filteredStatusBorrowBooks.add(bbd);
            }
        }
        
    }
    
}
