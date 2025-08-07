/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casoevaluado2;
import javax.swing.JOptionPane;

/**
 *
 * @author Genesis
 */
public class CasoEvaluado2 {
    public static void main(String[] args) {
        Hotel hotel = new Hotel(5, 5); //Crear hotel y sus habitaciones por piso

        boolean seguir = true; // Ciclo para repetir cuantas veces quiera
        
        while (seguir) {
            // Las opciones disponibles al usuario
            String opcion = JOptionPane.showInputDialog( "MENÚ DEL HOTEL\n\n" +
                    "1 - Ver habitaciones\n" + "2 - Cambiar datos de una habitación\n" + 
                    "3 - Ver resumen del hotel\n" + "4 - Salir\n\n" + "Coloque el número de la opción:");

            //Mostrar opcion el usuario
            switch (opcion) {
                case "1":
                    hotel.mostrarEstadoHotel(); // Ver las habitaciones
                    break;
                case "2":
                    hotel.modificarHabitacion(); // Cambia los datos
                    break;
                case "3":
                    hotel.mostrarResumen(); // Nos muestra lo que llevamos
                    break;
                case "4":
                    seguir = false;
                    JOptionPane.showMessageDialog(null, "Gracias por usar el sistema.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Intente otra vez.");
                    break;
            }
        }
    }
}

    