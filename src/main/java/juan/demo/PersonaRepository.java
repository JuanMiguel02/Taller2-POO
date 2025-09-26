package juan.demo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

//Clase que guarda toda la lista de personas
public class PersonaRepository {
    /*
    * El ObservableList es una lista reactiva, es decir, cada vez que se agrega, modifica o
    * elimina un elemento, notifica a los "observadores". En este caso, el observador es una
    * TableView, la cual se actualiza automaticamente gracias a este tipo de lista
    */

    private static final ObservableList<Person> people = FXCollections.observableArrayList(
            //Elementos creados para que la lista no comience vacía
            new Person("Juan", "M", 20, "Armenia"),
            new Person("María", "F", 21, "Armenia")
    );
    //Método para acceder a las personas de la lista
    public static ObservableList<Person> getPersonas(){
        return people;
    }
    //Método para añadir personas a la lista
    public static void addPersona(Person person){
        if(person != null){
            people.add(person);
        }

    }
}
