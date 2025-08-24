package gs.hexagonaldemo.primerproyecto.controller;

import gs.hexagonaldemo.primerproyecto.utils.ErrorMessage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML
    public ComboBox<String> accountTypeChoose;

    @FXML
    public Label errorLb;

    @FXML
    public TextField accountNameInput;

    @FXML
    public TextField passwordInput;

    @FXML
    public Button loginBtn;

    ObservableList<String> list = FXCollections.observableArrayList("Management", "Cliente", "Choose account");

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        accountTypeChoose.setItems(list);
        accountTypeChoose.setValue("Choose account");

        //escondiendo label error
        errorLb.setVisible(false);

        loginBtn.setOnAction( act ->{
            onClickLogin();
        });
    }

    public void onClickLogin(){
        System.out.println("loguenado el usuario");
        //opteniendo datos del la vista

        String accountType = accountTypeChoose.getValue();

        if(accountType.equalsIgnoreCase("Choose account")){
            errorLb.setText(ErrorMessage.INVALID_TYPE__MESSAGE);
            errorLb.setVisible(true);
            return;
        }

        String accountname = accountNameInput.getText();
        String password = passwordInput.getText();

        System.out.println("accountname: "+accountname);
        System.out.println("password: "+password);

        if(accountname.isBlank() || password.isBlank()){
            errorLb.setText(ErrorMessage.EMPTY_FIELD_MESSAGE);
            errorLb.setVisible(true);
            return;
        }

        if(!accountname.equalsIgnoreCase("Admin") && !password.equalsIgnoreCase("Admin01")){
            errorLb.setText(ErrorMessage.INVALID_CREDENTIAL__MESSAGE);
            errorLb.setVisible(true);
            return;
        }

        System.out.println("usuario autenticado correctamente");


    }


}
