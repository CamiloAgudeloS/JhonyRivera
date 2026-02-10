package com.example.jhony;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import javax.swing.*;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
             JOptionPane.showMessageDialog(null,"Hola Mundo ");
        JOptionPane.showMessageDialog(null,"Hola ");
    }
}
