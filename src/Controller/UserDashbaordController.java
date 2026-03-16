package Controller;

import Database.BookDatabaseHandler;
import Database.BorrowBookDetailsDatabaseHandler;
import static Database.BorrowBookDetailsDatabaseHandler.DeleteBorrowBookDetails;
import Model.Book;
import Model.BorrowBook;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import MainPkg.MainClass;
import static MainPkg.MainClass.MainUser;
import static MainPkg.MainClass.SetStageData;
import static MainPkg.MainClass.books;
import static MainPkg.MainClass.borrowBooks;
import static MainPkg.MainClass.borrowBooksDetails;
import static MainPkg.MainClass.categories;
import Model.BorrowBookDetails;
import java.time.LocalDate;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

public class UserDashbaordController implements Initializable {

    @FXML private Label SidebarHome;
    @FXML private Label SideBarBorrowBook;
    @FXML private Label SideBarBorrowedBooks;
    @FXML private AnchorPane AnchorPaneHome;
    @FXML private AnchorPane AnchorPaneBorrowBook;
    @FXML private AnchorPane AnchorPaneBorrowedBooks;
    
    @FXML private Label welcomeUser;
    @FXML private ImageView MainUserImage;
    @FXML private Label MainUserFullName;
    @FXML private ImageView logoutIcon;
    
    @FXML private ImageView BookImage;
    @FXML private TextField titleTf;
    @FXML private TextField authorTf;
    @FXML private TextField isbnTf;
    @FXML private TextField publishDateTf;
    @FXML private TextField copyCountTf;
    @FXML private TextField pageCountTf;
    @FXML private TextField publisherTf;
    @FXML private TextField categoryTf;
    @FXML private TextField languageTf;
    
    @FXML private Button borrowButton;
    @FXML private ComboBox<String> selectCategoryComboBox;
    @FXML private ComboBox<String> selectBookComboBox;
    
    
    public static ObservableList<String> oneTypeBooks = FXCollections.observableArrayList();
    public static int book_id = -1;
    @FXML private FlowPane root;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        logoutIcon.setImage(new Image(MainClass.class.getResourceAsStream("/images/log-out.png")));
        SidebarHome.getStyleClass().add("sidebarLabel");
        SideBarBorrowBook.getStyleClass().add("sidebarLabel");
        SideBarBorrowedBooks.getStyleClass().add("sidebarLabel");
        SetSelectedSidebar(SidebarHome, AnchorPaneHome);
        
        MainUserImage.imageProperty().bind(
            Bindings.createObjectBinding(()-> new Image(MainUser.getProfileImagePath()), MainUser.ProfileImagePathProperty())
        );
        MainUserFullName.textProperty().bind(MainUser.FullNameProperty());
        welcomeUser.textProperty().bind(MainUser.FullNameProperty());
        
        BookImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/books.png")));

        selectCategoryComboBox.setItems(categories);
        selectBookComboBox.setItems(oneTypeBooks);
        setStatusToBorrow();
        refreshBorrowedBooks();
    }    

    @FXML
    private void ShowSidebarHome(MouseEvent event) {
        SetSelectedSidebar(SidebarHome, AnchorPaneHome);
    }

    @FXML
    private void ShowSideBarBorrowBook(MouseEvent event) {
        SetSelectedSidebar(SideBarBorrowBook, AnchorPaneBorrowBook);
    }

    @FXML
    private void ShowSideBarBorrowedBooks(MouseEvent event) {
        SetSelectedSidebar(SideBarBorrowedBooks, AnchorPaneBorrowedBooks);
    }
    
    public void SetSelectedSidebar(Label selectedLabel, AnchorPane selectedAnchorPane){
        SidebarHome.getStyleClass().remove("selectedLabel");
        SideBarBorrowBook.getStyleClass().remove("selectedLabel");
        SideBarBorrowedBooks.getStyleClass().remove("selectedLabel");
        selectedLabel.getStyleClass().add("selectedLabel");
        AnchorPaneHome.setVisible(false);
        AnchorPaneBorrowBook.setVisible(false);
        AnchorPaneBorrowedBooks.setVisible(false);
        selectedAnchorPane.setVisible(true);
        
    }

    @FXML
    private void LogOut(MouseEvent event) {
        MainClass.UserStage.close();
        MainClass.LoginStage.show();
    }

    @FXML
    private void searchBook(ActionEvent event) {
        boolean hasError = false;
        if(!validateCombobox(selectCategoryComboBox)){
            hasError = true;
        }
        if(!validateCombobox(selectBookComboBox)){
            hasError = true;
        }
        if(!hasError){
            String BookName = selectBookComboBox.getValue();
            String BookData[] = BookName.split("-");
            int bookId = Integer.parseInt(BookData[0]);
            Book selectedBook = getSelectedBook(bookId);
            if (selectedBook != null) {
                book_id = bookId;
                titleTf.setText(selectedBook.getTitle());
                authorTf.setText(selectedBook.getAuthor());
                categoryTf.setText(selectedBook.getCategory());
                isbnTf.setText(selectedBook.getIsbn());
                publishDateTf.setText(selectedBook.getPublishDate());
                languageTf.setText(selectedBook.getLanguage());
                pageCountTf.setText(String.format("%d", selectedBook.getPageCount()));
                copyCountTf.setText(String.format("%d", selectedBook.getCopyCount()));
                publisherTf.setText(selectedBook.getPublisher());
                BookImage.setImage(new Image(MainClass.class.getResourceAsStream(selectedBook.getBookImagePath())));
                String Status = CheckBorrowStatus(MainUser.getId(), bookId);
                if(Status == null){
                    setStatusToBorrow();
                }else if(Status.equalsIgnoreCase("pending")){
                    setStatusToPending();
                }else if(Status.equalsIgnoreCase("approved")){
                    setStatusToApproved();
                }
            }
        }
    }
    
    public String CheckBorrowStatus(int userId, int bookId){
        String status = null;
        for(BorrowBookDetails bbd:borrowBooksDetails){
            if(bbd.getUserId() == userId && bbd.getBookId()== bookId)
                status = bbd.getStatus();
        }
        return status;
    }
    
    public static Book getSelectedBook(int bookId){
        Book book = null;
        for(Book b:books){
            if(b.getId()== bookId)
                book =b;
        }
        return book;
    }
    
    public boolean validateCombobox(ComboBox<String> cb){
        boolean validate =false;
        if(cb.getValue() == null){
            cb.getStyleClass().removeAll("EmptyBox", "FullBox");
            cb.getStyleClass().add("EmptyBox");
        }else{
            cb.getStyleClass().removeAll("EmptyBox", "FullBox");
            cb.getStyleClass().add("FullBox");
            validate = true;
        }
        return validate;
    }
    
    
    @FXML
    private void borrowBook(ActionEvent event) {
        if(book_id > 0){
         Book b= getBookDetails(book_id);
            if( b!= null){
                borrowBooks.add(new BorrowBook(MainUser.getId(), book_id));
                BorrowBookDetails borrowBookDetails= new BorrowBookDetails(MainUser.getId(), MainUser.getUserName(), MainUser.getProfileImagePath(), b.getId(), b.getTitle(), b.getBookImagePath(), "Pending", null);
                borrowBooksDetails.add(borrowBookDetails);
                BorrowBookDetailsDatabaseHandler.AddBorrowBookDetails(borrowBookDetails);
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Your Request is Pending...");
                alert.showAndWait();
                refreshBorrowedBooks();
                clearFields(event);
            }
        }else{
            Alert alert = new Alert(Alert.AlertType.WARNING, "Please Make Search...");
            alert.showAndWait();
        }
    }
    
    public Book getBookDetails(int bid){
        Book book = null;
        for(Book b:books){
            if(b.getId() == bid){
                book = b;
            }
        }
        return book;
    }
    
    @FXML
    private void clearFields(ActionEvent event) {
        selectCategoryComboBox.setValue(null);
        selectBookComboBox.setValue(null);
        selectCategoryComboBox.getStyleClass().removeAll("EmptyBox", "FullBox");
        selectBookComboBox.getStyleClass().removeAll("EmptyBox", "FullBox");
        titleTf.clear();
        authorTf.clear();
        isbnTf.clear();
        publishDateTf.clear();
        categoryTf.clear();
        languageTf.clear();
        pageCountTf.clear();
        copyCountTf.clear();
        publisherTf.clear();
        BookImage.setImage(new Image(MainClass.class.getResourceAsStream("/images/books.png")));
        setStatusToBorrow();
        book_id = -1;
        
    }

    @FXML
    private void EditProfile(MouseEvent event) throws IOException {
        Parent profileDashboardRoot = FXMLLoader.load(getClass().getResource("/View/ProfileDashboard.fxml"));
        Scene profileScene = new Scene(profileDashboardRoot);
        SetStageData(MainClass.ProfileStage, profileScene, "logo.png", "Profile Dashboard", 485, 30);
         
        MainClass.UserStage.close();
        MainClass.ProfileStage.show();
    }

    @FXML
    private void selectCategoryOnAction(ActionEvent event) {
        oneTypeBooks.clear();
        for(Book book:books){
            if(book.getCategory().equals(selectCategoryComboBox.getValue()))
                oneTypeBooks.add(book.getId()+"-"+book.getTitle());
        }
    }
    
    private void setStatusToPending() {
        borrowButton.getStyleClass().removeAll("PendingStatus", "ApprovedStatus", "BorrowStatus");
        borrowButton.getStyleClass().add("PendingStatus");
        borrowButton.setText("Pending");
        borrowButton.setDisable(true);
    }
    
    private void setStatusToApproved() {
        borrowButton.getStyleClass().removeAll("PendingStatus", "ApprovedStatus", "BorrowStatus");
        borrowButton.getStyleClass().add("ApprovedStatus");
        borrowButton.setText("Approved");
        borrowButton.setDisable(true);
    }
    
    private void setStatusToBorrow() {
        borrowButton.getStyleClass().removeAll("PendingStatus", "ApprovedStatus", "BorrowStatus");
        borrowButton.getStyleClass().add("BorrowStatus");
        borrowButton.setText("Borrow");
        borrowButton.setDisable(false);
    }

    @FXML
    private void SideBarLogOut(MouseEvent event) {
        MainClass.UserStage.close();
        MainClass.LoginStage.show();
    }
    
    private VBox createBorrowedBookItem(BorrowBookDetails bbd){
        VBox vb = new VBox(8);
        vb.setPadding(new Insets(10));
        ImageView bookImage = new ImageView(new Image(bbd.getBookImage()));
        bookImage.setFitHeight(140);
        bookImage.setFitWidth(145);
        Label bookTitle = new Label(bbd.getBookTitle());
        bookTitle.setStyle("-fx-font-weight: 900; -fx-font-size: 16;");
        String DeliverDate= (bbd.getDeliverDate()==null)? "---":bbd.getDeliverDate();
        Label deliverDate = new Label("Deliver Date: "+ DeliverDate);
        deliverDate.setStyle("-fx-text-fill: grey; -fx-font-weight: 800;");
        Label bookStatus = new Label("Status: " + bbd.getStatus());
        Button statusBtn = new Button();
        statusBtn.setPrefWidth(85);
        statusBtn.setPrefHeight(37);
        statusBtn.getStyleClass().removeAll("PendingStatus_BbdIemBtn","ReturnStatus_BbdIemBtn");
        if(bbd.getStatus().equals("Pending")){
            statusBtn.setText("Pending");
            statusBtn.setDisable(true);
            statusBtn.getStyleClass().add("PendingStatus_BbdIemBtn");}
        else{
            statusBtn.setText("Return");
            statusBtn.getStyleClass().add("ReturnStatus_BbdIemBtn");}
        vb.getChildren().addAll(bookImage, bookTitle, deliverDate, bookStatus, statusBtn);
        vb.setAlignment(Pos.TOP_CENTER);
        vb.getStyleClass().add("BorrowedBookItem");
        vb.setPrefHeight(290);
        vb.setPrefWidth(242);
        statusBtn.setOnAction(e->{
            Book b = getSelectedBook(bbd.getBookId());
            int indexOfBook = books.indexOf(b);
            int copyCount = b.getCopyCount();
            b.setCopyCount(copyCount+1);
            books.set(indexOfBook, b);
            BookDatabaseHandler.UpdateCopyCountOfBook(b);
            borrowBooksDetails.remove(bbd);
            DeleteBorrowBookDetails(bbd);
            root.getChildren().remove(vb);
            refreshBorrowedBooks();
        });
        return vb;
    }

    
    private void refreshBorrowedBooks(){
        root.getChildren().clear();
        for (BorrowBookDetails bbd:borrowBooksDetails) {
            if(bbd.getUserId() == MainUser.getId()){
                VBox vb = createBorrowedBookItem(bbd);
                root.getChildren().add(vb);
            }
        }
        if(root.getChildren().isEmpty()){
            Label NoBorrowedBooksLabel = new Label("No Borrowed Books Found ....");
            NoBorrowedBooksLabel.setStyle("-fx-text-fill: white; -fx-font-weight: 900; -fx-font-size: 50px; -fx-background-color: #700041; -fx-padding: 20;");
            root.getChildren().add(NoBorrowedBooksLabel);
        }
    }
}
