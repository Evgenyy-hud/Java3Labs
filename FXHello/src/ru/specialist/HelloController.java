package ru.specialist;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController implements Initializable{
	
	Hello model;
	
    @FXML
    private Label labelHello;

    @FXML
    private Button onHelloPress;

    @FXML
    private TextField txtUserName;

    @FXML
    void onHelloPress(ActionEvent event) {
    	model.setUserName(txtUserName.getText());
    	labelHello.setText(model.getHello());

    }

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		this.model = new Hello();
		
	}

}
