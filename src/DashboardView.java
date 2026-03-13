

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import ui.ProductTableView;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import com.example.optical.AddProductForm;
import com.example.optical.SellProductForm;

import javafx.geometry.Insets;

public class DashboardView {

    private BorderPane view;

    public DashboardView(){

        view = new BorderPane();

        ProductTableView tableView = new ProductTableView();

        // Sidebar
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));

        Button addProductBtn = new Button("Add Product");
        Button sellProductBtn = new Button("Sell Product");
        Button deleteBtn = new Button("Delete Product");
       TextField searchField = new TextField();
    searchField.setPromptText("Search product...");

     searchField.textProperty().addListener((obs, oldValue, newValue) -> {
      tableView.searchProduct(newValue);
});

        sidebar.getChildren().addAll(addProductBtn, sellProductBtn, deleteBtn);

        // Top title
        Label title = new Label("Optical Shop Inventory Dashboard");
        title.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        // Center layout
        VBox centerLayout = new VBox(20);
        centerLayout.setPadding(new Insets(20));

        centerLayout.getChildren().addAll(title, searchField, tableView.getView());

        view.setLeft(sidebar);
        view.setCenter(centerLayout);

        // Button actions
        addProductBtn.setOnAction(e -> new AddProductForm(tableView));
        sellProductBtn.setOnAction(e -> new SellProductForm(tableView));
        deleteBtn.setOnAction(e -> tableView.deleteSelectedProduct());
    }

    public BorderPane getView(){
        return view;
    }
}