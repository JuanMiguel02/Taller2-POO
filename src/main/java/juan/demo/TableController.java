package juan.demo;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

//Clase que controla la tabla
public class TableController {
    @FXML
    private TableView<Person> table;    //La tabla

    //Las columnas de la tabla
    //Reciben la clase Persona y el tipo de dato
    @FXML
    private TableColumn<Person, String> name;
    @FXML
    private TableColumn<Person, String> gender;
    @FXML
    private TableColumn<Person, String> city;
    @FXML
    private TableColumn<Person, Integer> id;
    @FXML
    private TableColumn<Person, Integer> age;

    //Método para cargar los valores de la tabla
    public void initialize() {
        //Se seleccionan las propiedades de la clase para mostrarlas en cada columna
        //El parámetro que entra en PropertyValueFactory debe coincidir con el getter correspondiente a la propiedad
        //Luego lo muestra en la respectiva columna
        id.setCellValueFactory(new PropertyValueFactory<>("id"));
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        age.setCellValueFactory(new PropertyValueFactory<>("age"));
        gender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        city.setCellValueFactory(new PropertyValueFactory<>("city"));

        //Se cargan las personas guardadas en la lista
        ObservableList<Person> list = PersonaRepository.getPersonas();
        table.setItems(list);
        //Se ordenan las ID de menor a mayor
        id.setSortType(TableColumn.SortType.ASCENDING);
        table.getSortOrder().add(id);
    }
}


