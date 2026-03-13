package ui;

import Model.Product;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

public class ProductTableView {

    private TableView<Product> table;
    private ObservableList<Product> productList;

    public ProductTableView() {
        table = new TableView<>();

        // Columns
        TableColumn<Product, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Product, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Product, String> categoryCol = new TableColumn<>("Category");
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));

        TableColumn<Product, Double> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        TableColumn<Product, Integer> qtyCol = new TableColumn<>("Quantity");
        qtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        table.getColumns().addAll(idCol, nameCol, categoryCol, priceCol, qtyCol);

        // Product List
        productList = FXCollections.observableArrayList();
        table.setItems(productList);

        // Low Stock Highlight Feature
        table.setRowFactory(tv -> new TableRow<Product>() {
            @Override
            protected void updateItem(Product item, boolean empty) {
                super.updateItem(item, empty);

                if (item == null || empty) {
                    setStyle("");
                } else if (item.getQuantity() < 5) {
                    setStyle("-fx-background-color: #ff4d4d;");
                } else {
                    setStyle("");
                }
            }
        });
    }

    // Add Product
    public void addProduct(Product product) {
        productList.add(product);
    }

    // Sell Product
    public void sellProduct(int id, int qty) {
        for (Product p : productList) {
            if (p.getId() == id) {
                if (p.getQuantity() >= qty) {
                    p.setQuantity(p.getQuantity() - qty);
                    table.refresh();
                    showReceipt(p, qty);

                    if (p.getQuantity() < 5) {
                        Alert alert = new Alert(Alert.AlertType.WARNING);
                        alert.setTitle("Low Stock Warning");
                        alert.setHeaderText("Low Stock Alert");
                        alert.setContentText(p.getName() + " only " + p.getQuantity() + " left!");
                        alert.showAndWait();
                    }
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setContentText("Not enough stock!");
                    alert.showAndWait();
                }
                return;
            }
        }
    }

    // Delete Selected Product
    public void deleteSelectedProduct() {
        Product selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            productList.remove(selected);
        }
    }

    // Show Receipt
private void showReceipt(Product product, int qtySold) {
    double total = product.getPrice() * qtySold;
    
    Alert receipt = new Alert(Alert.AlertType.INFORMATION);
    receipt.setTitle("Sales Receipt");
    receipt.setHeaderText("Sale Completed");
    
    // Set the content text first to help determine size
    String contentText = 
        "Product : " + product.getName() + "\n" +
        "Category: " + product.getCategory() + "\n" +
        "Price   : $" + String.format("%.2f", product.getPrice()) + "\n" +
        "Quantity: " + qtySold + "\n\n" +
        "Total   : $" + String.format("%.2f", total) + "\n" +
        "Date    : " + java.time.LocalDate.now();
    
    receipt.setContentText(contentText);
    
    // Get the DialogPane and apply dark theme
    DialogPane dialogPane = receipt.getDialogPane();
    
    // Store original preferred width
    double preferredWidth = dialogPane.getPrefWidth();
    
    // Apply dark theme styling while preserving width
    dialogPane.setStyle(
        "-fx-background-color: #ffffff;" +
        "-fx-text-fill: rgb(0, 0, 0);" +
        "-fx-pref-width: " + (preferredWidth > 0 ? preferredWidth : 400) + "px;" +
        "-fx-min-width: 350px;" +
        "-fx-max-width: 500px;"
    );
    
    // Style the header panel
    dialogPane.lookup(".header-panel").setStyle(
        "-fx-background-color: #ffffff;" +
        "-fx-text-fill: #030303;" +
        "-fx-padding: 10px;"
    );
    
    // Style the header label if it exists
    Label headerLabel = (Label) dialogPane.lookup(".header-panel .label");
    if (headerLabel != null) {
        headerLabel.setStyle(
            "-fx-text-fill: #000000;" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;"
        );
    }
    
    // Style the content label
    Label contentLabel = (Label) dialogPane.lookup(".content.label");
    if (contentLabel != null) {
        contentLabel.setStyle(
            "-fx-text-fill: #000000;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 15px;"
        );
    }
    
    // Style the button bar
    dialogPane.lookup(".button-bar").setStyle(
        "-fx-background-color: #fefefe;" +
        "-fx-padding: 10px;"
    );
    
    // Style the OK button
    Button okButton = (Button) dialogPane.lookupButton(ButtonType.OK);
    okButton.setStyle(
        "-fx-background-color: #fcfcfc;" +
        "-fx-text-fill: #050505;" +
        "-fx-font-weight: bold;" +
        "-fx-background-radius: 3px;" +
        "-fx-padding: 8px 20px;" +
        "-fx-cursor: hand;"
    );
    
    // Add hover effect
    okButton.setOnMouseEntered(e -> 
        okButton.setStyle(
            "-fx-background-color: #ffffff;" +
            "-fx-text-fill: #000000;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 3px;" +
            "-fx-padding: 8px 20px;" +
            "-fx-cursor: hand;"
        )
    );
    
    okButton.setOnMouseExited(e -> 
        okButton.setStyle(
            "-fx-background-color: #e3e3e3;" +
            "-fx-text-fill: #000000;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 3px;" +
            "-fx-padding: 8px 20px;" +
            "-fx-cursor: hand;"
        )
    );
    
    // Force the dialog to size itself appropriately
    dialogPane.setPrefWidth(400); // Set a consistent width
    dialogPane.setMinWidth(350);
    dialogPane.setMaxWidth(500);
    
    receipt.showAndWait();
}

       
    // Get View
    public VBox getView() {
        VBox layout = new VBox(table);
        return layout;
    }

    // Search Product
    public void searchProduct(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            table.setItems(productList);
            return;
        }

        ObservableList<Product> filteredList = FXCollections.observableArrayList();
        for (Product p : productList) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                p.getCategory().toLowerCase().contains(keyword.toLowerCase())) {
                filteredList.add(p);
            }
        }
        table.setItems(filteredList);
    }
}