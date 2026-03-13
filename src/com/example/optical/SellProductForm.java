package com.example.optical;

import javafx.stage.Stage;
import ui.ProductTableView;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.geometry.Insets;

public class SellProductForm {

    public SellProductForm(ProductTableView tableView){

        Stage stage = new Stage();

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        TextField idField = new TextField();
        idField.setPromptText("Product ID");

        TextField qtyField = new TextField();
        qtyField.setPromptText("Quantity");

        Button sellBtn = new Button("Sell Product");

        sellBtn.setOnAction(e -> {

            int id = Integer.parseInt(idField.getText());
            int qty = Integer.parseInt(qtyField.getText());

            tableView.sellProduct(id, qty);

        });

        layout.getChildren().addAll(
                new Label("Sell Product"),
                idField,
                qtyField,
                sellBtn
        );

        Scene scene = new Scene(layout,300,250);

        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );

        stage.setTitle("Sell Product");
        stage.setScene(scene);
        stage.show();
    }
}