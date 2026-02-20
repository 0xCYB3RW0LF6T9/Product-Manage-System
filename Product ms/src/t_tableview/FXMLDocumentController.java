/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML2.java to edit this template
 */
package t_tableview;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 *
 * @author CYB3R_W0LF
 */
public class FXMLDocumentController implements Initializable {

    private Label label;
    @FXML
    private TableView<Product> tableView;
    @FXML
    private TableColumn<Product, String> product;
    @FXML
    private TableColumn<Product, Integer> price;
    @FXML
    private TableColumn<Product, Integer> quantity;

    ObservableList<Product> list = FXCollections.observableArrayList();
    @FXML
    private TextField nameField;
    @FXML
    private TextField priceField;
    @FXML
    private TextField qunatityField;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        product.setCellValueFactory(new PropertyValueFactory<Product, String>("name"));
        price.setCellValueFactory(new PropertyValueFactory<Product, Integer>("price"));
        quantity.setCellValueFactory(new PropertyValueFactory<Product, Integer>("quantity"));

        tableView.setItems(list);
        tableView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

    }

    @FXML
    private void onClickAction(ActionEvent event) {

        String name = nameField.getText();

        if (name.equals("")) {
            return;
        }
        int price = Integer.parseInt(priceField.getText());
        int quantity = Integer.parseInt(qunatityField.getText());

        Product pd = new Product(name, price, quantity);
        list.add(pd);

    }

    @FXML
    private void DeleteOnAchtion(ActionEvent event) {

        Product pd = (Product) tableView.getSelectionModel().getSelectedItem();
        list.remove(pd);

    }

}
