package com.example.demo;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {
    @FXML
    private Label DetailLabel, NadpisLabel, spatneJmenoLabel, spatnyPredmetLabel, spatnaObtiznostLabel;
    @FXML
    private Button PridatButton, UpravitButton, SmazatButton,DetailButton;
    @FXML
    private RadioButton MatRadioButton,AnjRadioButton,CjRadioButton,NizkaRadioButton,StredniRadioButton,VysokaRadioButton;
    @FXML
    private CheckBox SplnenoCheckBox;
    @FXML
    private TextField UkolyTextField;
    @FXML
    private ListView<Ukol> UkolyListView;
    @FXML
    private MenuItem konecMenuItem,showAllMenuItem,ShowFinishedMenuItem,ShowNotFinishedMenuItem;
    @FXML

    ObservableList<Ukol> seznam = FXCollections.observableArrayList();
    ObservableList<Ukol> seznamSplnene = FXCollections.observableArrayList();
    ObservableList<Ukol> seznamNesplnene = FXCollections.observableArrayList();

    @FXML
    ToggleGroup toggleGroup = new ToggleGroup();

    @FXML
    public void initialize(){
        UkolyListView.setItems(seznam);
        UpravitButton.setDisable(true);
        SmazatButton.setDisable(true);
        DetailButton.setDisable(true);
    }


    @FXML
    public void onPridatButtonClick(){
        if (UkolyTextField.getText().isEmpty()){
            spatneJmenoLabel.setText("Nezadal jste jméno!");
        }else {
            Ukol ukol = new Ukol();

            ukol.setName(UkolyTextField.getText());

            if (MatRadioButton.isSelected()) {
                ukol.setPredmet(MatRadioButton.getText());
            } else if (AnjRadioButton.isSelected()) {
                ukol.setPredmet(AnjRadioButton.getText());
            } else if (CjRadioButton.isSelected()) {
                ukol.setPredmet(CjRadioButton.getText());
            }

            if (SplnenoCheckBox.isSelected()) {
                ukol.setSplneno(true);
            } else {
                ukol.setSplneno(false);
            }

            if (VysokaRadioButton.isSelected()) {
                ukol.setObtiznost(VysokaRadioButton.getText());
            } else if (NizkaRadioButton.isSelected()) {
                ukol.setObtiznost(NizkaRadioButton.getText());
            } else if (StredniRadioButton.isSelected()) {
                ukol.setObtiznost(StredniRadioButton.getText());
            }
            if (SplnenoCheckBox.isSelected()) {
                seznamSplnene.add(ukol);
            } else {
                seznamNesplnene.add(ukol);
            }
            seznam.add(ukol);
            spatneJmenoLabel.setText("");

            UkolyTextField.clear();

            MatRadioButton.setSelected(false);
            AnjRadioButton.setSelected(false);
            CjRadioButton.setSelected(false);

            SplnenoCheckBox.setSelected(false);

            NizkaRadioButton.setSelected(false);
            StredniRadioButton.setSelected(false);
            VysokaRadioButton.setSelected(false);

        }
    }
    @FXML
    public void showDetailLabel(){
        if (UkolyListView.getSelectionModel().getSelectedItem()==null){
            DetailLabel.setText("Není vybraný žádný ůkol!!!");
        }

        Ukol ukol = UkolyListView.getSelectionModel().getSelectedItem();
        DetailLabel.setText("Název: "+ukol.getName()+", Předmět: "+ukol.getPredmet()+", Priorita: "+ukol.getObtiznost());
    }
    @FXML
    public void onSmazatButtonClick(){
        Ukol ukol = UkolyListView.getSelectionModel().getSelectedItem();
        UkolyListView.getItems().remove(ukol);
    }

    @FXML
    public void onUpravitButtonClick(){
        Ukol ukol = UkolyListView.getSelectionModel().getSelectedItem();
        if (UkolyTextField.getText()!= ""){
            ukol.setName(UkolyTextField.getText());
        }
        if (MatRadioButton.isSelected()){
            ukol.setPredmet(MatRadioButton.getText());
        } else if (AnjRadioButton.isSelected()){
            ukol.setPredmet(AnjRadioButton.getText());
        } else if (CjRadioButton.isSelected()){
            ukol.setPredmet(CjRadioButton.getText());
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

        UkolyListView.refresh();

    }

    @FXML
    public void onMouseClickDetail(){

        Ukol ukol = UkolyListView.getSelectionModel().getSelectedItem();

        DetailButton.setDisable(false);
        SmazatButton.setDisable(false);
        UpravitButton.setDisable(false);

        UkolyTextField.setText(ukol.getName());

        if (ukol.getPredmet().equals(MatRadioButton.getText())){
            MatRadioButton.setSelected(true);
            AnjRadioButton.setSelected(false);
            CjRadioButton.setSelected(false);
        } else if (ukol.getPredmet().equals(AnjRadioButton.getText())){
            AnjRadioButton.setSelected(true);
            CjRadioButton.setSelected(false);
            MatRadioButton.setSelected(false);
        } else if (ukol.getPredmet().equals(CjRadioButton.getText())){
            CjRadioButton.setSelected(true);
            MatRadioButton.setSelected(false);
            AnjRadioButton.setSelected(false);
        }

        if (ukol.getObtiznost().equals(VysokaRadioButton.getText())){
            VysokaRadioButton.setSelected(true);
            StredniRadioButton.setSelected(false);
            NizkaRadioButton.setSelected(false);
        } else if (ukol.getObtiznost().equals(NizkaRadioButton.getText())){
            NizkaRadioButton.setSelected(true);
            StredniRadioButton.setSelected(false);
            VysokaRadioButton.setSelected(false);
        } else if (ukol.getObtiznost().equals(StredniRadioButton.getText())){
            StredniRadioButton.setSelected(true);
            NizkaRadioButton.setSelected(false);
            VysokaRadioButton.setSelected(false);
        }

        if(ukol.getSplneno() == true){
            SplnenoCheckBox.setSelected(true);
        }

    }

    @FXML
    public void closeButtonClick(){
        Platform.exit();
    }

    @FXML
    public void onJenomDokonceneButtonClick(){
        UkolyListView.setItems(seznamSplnene);
    }

    @FXML
    public void onJenomNeDokonceneButtonClick(){
        UkolyListView.setItems(seznamNesplnene);
    }

    @FXML
    public void onVsechnyButtonClick(){
        UkolyListView.setItems(seznam);
    }





}
