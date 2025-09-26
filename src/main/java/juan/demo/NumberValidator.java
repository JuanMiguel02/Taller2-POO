package juan.demo;

import javax.swing.*;

//Clase para validar los números ingresados
public class NumberValidator {
    public static Integer validateNumber(String texto){
        try{
            //convierte la cadena de texto a un número Integer
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) { //Excepción para cuando se ingresa algo que no es un número
            JOptionPane.showMessageDialog(null, "Ingrese un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
