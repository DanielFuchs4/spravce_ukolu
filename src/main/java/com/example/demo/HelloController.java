package com.example.demo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {
    @FXML
    private Label DetailLabel, NadpisLabel;
    @FXML
    private Button PridatButton;
    @FXML
    private RadioButton MatRadioButton,AnjRadioButton,CjRadioButton,NizkaRadioButton,StredniRadioButton,VysokaRadioButton;
    @FXML
    private CheckBox SplnenoCheckBox;
    @FXML
    private TextField UkolyTextField;
    @FXML
    private ListView<Ukol> UkolyListView;

    ObservableList<Ukol> seznam = FXCollections.observableArrayList();

    @FXML
    public void initialize(){
        UkolyListView.setItems(seznam);
    }



    public void onPridatButtonClick(){
        Ukol ukol = new Ukol();

        ukol.setName(UkolyTextField.getText());

        if (MatRadioButton.isSelected()){
            ukol.setObtiznost(MatRadioButton.getText());
        } else if (AnjRadioButton.isSelected()){
            ukol.setObtiznost(AnjRadioButton.getText());
        } else if (CjRadioButton.isSelected()){
            ukol.setObtiznost(CjRadioButton.getText());
        }

        if (SplnenoCheckBox.isSelected()){
            ukol.setSplneno(true);
        } else {
            ukol.setSplneno(false);
        }

        if (VysokaRadioButton.isSelected()){
            ukol.setObtiznost(VysokaRadioButton.getText());
        } else if (NizkaRadioButton.isSelected()){
            ukol.setObtiznost(NizkaRadioButton.getText());
        } else if (StredniRadioButton.isSelected()){
            ukol.setObtiznost(StredniRadioButton.getText());
        }

        seznam.add(ukol);
    }



}
