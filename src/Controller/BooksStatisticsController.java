package Controller;

import static Controller.LibrarianDashbaordController.filteredBooksStatistics;
import MainPkg.MainClass;
import static MainPkg.MainClass.BooksStatisticsStage;
import static MainPkg.MainClass.LibrarianStage;
import Model.Book;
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
public class BooksStatisticsController implements Initializable {

    @FXML private ImageView logoutIcon;
    @FXML private TextField FilterSearchTf;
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
    @FXML private TableView<Book> tableViewBooksStatistics;
   
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        logoutIcon.setImage(new Image(MainClass.class.getResourceAsStream("/images/log-out.png")));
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
        tableViewBooksStatistics.setItems(filteredBooksStatistics);
    }    

    @FXML
    private void LogOut(MouseEvent event) {
        BooksStatisticsStage.close();
        LibrarianStage.show();
    }

    @FXML
    private void Clear(ActionEvent event) {
        FilterSearchTf.clear();
    }
    
    public void filterTableView(String searchText){
        ObservableList<Book> tempFilteredBooks = FXCollections.observableArrayList(filteredBooksStatistics);
        if (searchText == null || searchText.isEmpty()){
            tableViewBooksStatistics.setItems(tempFilteredBooks);
            return;
        }
        ObservableList<Book> filteredSearchBooks= FXCollections.observableArrayList();
        String filter = searchText.toLowerCase();
        for(Book book:tempFilteredBooks){
            if( book.getAuthor().toLowerCase().contains(filter) || 
                book.getCategory().toLowerCase().contains(filter) ||
                String.valueOf(book.getCopyCount()).toLowerCase().contains(filter) ||
                book.getIsbn().toLowerCase().contains(filter) ||
                book.getLanguage().toLowerCase().contains(filter) ||
                String.valueOf(book.getPageCount()).toLowerCase().contains(filter) ||
                book.getPublishDate().toLowerCase().contains(filter) ||
                book.getPublisher().toLowerCase().contains(filter) ||
                book.getTitle().toLowerCase().contains(filter)){
                filteredSearchBooks.add(book);
            }
        }
        tableViewBooksStatistics.setItems(filteredSearchBooks);
    }

    @FXML
    private void searchInTable(KeyEvent event) {
        filterTableView(FilterSearchTf.textProperty().getValue());
    }

}
