package juan.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javax.swing.*;
import java.io.IOException;

//Clase controladora de escenas
public class SceneController {

    private Stage stage;
    private Scene scene;
    @FXML private TextField txtName, txtCity, txtAge;
    @FXML private ComboBox<String> comboGender;

    //Método para añadir personas a la tabla
    @FXML
    protected void btnAddPerson() {
        //Variables que reciben lo escrito en el TextField
        String name = txtName.getText();
        String city = txtCity.getText();
        String ageText = txtAge.getText();
        //Variable que recibe el género seleccionado de las posibles opciones
        String gender = comboGender.getSelectionModel().getSelectedItem();

        //Se valida que los campos no estén vacíos
        //El TextField devuelve una cadena vacía si no se escribe nada en el
        if (name.isEmpty() || gender.isEmpty() || city.isEmpty() || ageText.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Todos los campos deben estar llenos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        //El TextField solo recibe cadenas de texto
        //Convierto el número String a Integer
        Integer age = NumberValidator.validateNumber(ageText);

        //Si no es nulo, se procede a añadir la persona a la tabla
        if (age != null) {
            Person nueva = new Person(name, gender, age, city);
            PersonaRepository.addPersona(nueva);
            JOptionPane.showMessageDialog(null, "Persona agregada a la lista!");
        }
    }

    //Método para cambiar a la escena1
    public void switchToScene1(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ApplicationLaunch.class.getResource("scene1.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    //Método para cambiar a la escena2
    public void switchToScene2(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ApplicationLaunch.class.getResource("scene2.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(fxmlLoader.load());
        stage.setTitle("Tabla de Personas");
        stage.setScene(scene);
        stage.show();
    }
}

