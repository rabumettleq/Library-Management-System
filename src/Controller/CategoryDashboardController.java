package Controller;
//import static Controller.AdminDashbaordController.filterCategories;
import Database.CategoriesDatabaseHandler;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import MainPkg.MainClass;
import static MainPkg.MainClass.categories;

public class CategoryDashboardController implements Initializable {

    @FXML private TextField categoryTf;
    @FXML private Label categoryLabelError;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    

    @FXML
    private void AddCategory(ActionEvent event) {
        if(categoryTf.getText().isEmpty()){
            categoryLabelError.setText("Please Type the category you want to create!!");
        }else if(categories.contains(categoryTf.getText())){
            Alert alert = new Alert(Alert.AlertType.ERROR, "This category is already exists!!");
            alert.showAndWait();
            categoryTf.clear();
            categoryLabelError.setText("");
//        }else if(categories.isEmpty()){
//            categories.add(categoryTf.getText());
//            filterCategories.add("All");
//            filterCategories.add(categoryTf.getText());
//            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Category Added Successfully!!");
//            alert.showAndWait();
//            categoryTf.clear();
//            categoryLabelError.setText("");
        }else{
            categories.add(categoryTf.getText());
            CategoriesDatabaseHandler.AddCategory(categoryTf.getText());
//            filterCategories.add(categoryTf.getText());
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Category Added Successfully!!");
            alert.showAndWait();
            categoryTf.clear();
            categoryLabelError.setText("");
        }
    }

    
    @FXML
    private void Exit(ActionEvent event) {
        MainClass.CategoryManagement.close();
        MainClass.AdminStage.show();
    }
    
    
}
