package com.mycompany.ejemplo1;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PrimaryController {
    
    //atributo
        @FXML
    private Label lbRespuesta;

    @FXML
    private Button primaryButton;

    @FXML
    private TextField txtNumDos;

    @FXML
    private TextField txtNumUno;

    @FXML
    void obtenerNombre(ActionEvent event) {

    }
    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
    
    @FXML
    private void mostarMensaje() throws IOException {
        //App.setRoot("secondary");
        System.out.println("hola");
    }
    @FXML
    private void mostarMensajeInterfaz() throws IOException {
        //App.setRoot("secondary");
        lbRespuesta.setText("hollaaaa");
    }
        @FXML
    private void sumar() throws IOException {
        int numUno=Integer.parseInt(txtNumUno.getText());
        int numDos=Integer.parseInt(txtNumDos.getText());
        String resultado=String.valueOf(numUno + numDos);
       // String nombre = txtNombre.getText();
        lbRespuesta.setText(resultado);
    }
}
