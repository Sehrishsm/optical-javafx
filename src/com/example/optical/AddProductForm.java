package com.example.optical;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ui.ProductTableView;
import Model.Product;
import javafx.geometry.Insets;

public class AddProductForm {

    public AddProductForm(ProductTableView tableView) {
        Stage window = new Stage();
        window.setTitle("Add Product");

        TextField idField = new TextField();
        idField.setPromptText("Product ID");

        TextField nameField = new TextField();
        nameField.setPromptText("Product Name");

        ComboBox<String> categoryBox = new ComboBox<>();
        categoryBox.getItems().addAll(
            "Frames",
            "Lenses",
            "Contact Lens",
            "Accessories",
            "Cleaner"
        );
        categoryBox.setPromptText("Select Category");

        TextField priceField = new TextField();
        priceField.setPromptText("Price");

        TextField qtyField = new TextField();
        qtyField.setPromptText("Quantity");

        Button saveBtn = new Button("Save Product");

        saveBtn.setOnAction(e -> {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String category = categoryBox.getValue();
            double price = Double.parseDouble(priceField.getText());
            int qty = Integer.parseInt(qtyField.getText());

            Product product = new Product(id, name, category, price, qty);
            tableView.addProduct(product);
            window.close();
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
            new Label("Add New Product"),
            idField,
            nameField,
            categoryBox,
            priceField,
            qtyField,
            saveBtn
        );

        Scene scene = new Scene(layout, 300, 350);
        scene.getStylesheets().add(
            getClass().getResource("/style.css").toExternalForm()
        );

        window.setScene(scene);
        window.show();
    }
}
