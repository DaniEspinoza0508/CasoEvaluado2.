/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casoevaluado2;
import javax.swing.JOptionPane;

/**
 *
 * @author Genesis
 */
public class Hotel {
    //vestor
    private Habitacion[][] habitaciones;

    public Hotel(int pisos, int habitacionesPorPiso) {
        habitaciones = new Habitacion[pisos][habitacionesPorPiso];
        precargarHabitaciones();
    }

    private void precargarHabitaciones() {
        for (int piso = 0; piso < habitaciones.length; piso++) {
            for (int nume = 0; nume < habitaciones[piso].length; nume++) {
                String numero = (piso + 1) + "0" + (nume + 1);
                String tipo = "Simple";
                double precio = 450;
                String estado = "Libre";
                habitaciones[piso][nume] = new Habitacion(numero, tipo, precio, estado);
            }
        }
    }

    public void mostrarEstadoHotel() {
        String mensaje = "Estado actual del hotel:\n\n";
        for (int piso = 0; piso < habitaciones.length; piso++) {
            mensaje += "Piso " + (piso + 1) + ":\n";
            for (int nume = 0; nume < habitaciones[piso].length; nume++) {
                mensaje += habitaciones[piso][nume].toString() + "\n";
            }
            mensaje += "\n";
        }
        JOptionPane.showMessageDialog(null, mensaje);
    }

    public void modificarHabitacion() {
            String numero = JOptionPane.showInputDialog("Coloque el número de habitación:");
        for (int piso = 0; piso < habitaciones.length; piso++) {
            for (int nume = 0; nume < habitaciones[piso].length; nume++) {
                Habitacion habit = habitaciones[piso][nume];
                if (habit.getNumero().equals(numero)) {
                    String nuevoEstado = JOptionPane.showInputDialog("Nuevo estado (Libre/Ocupada/Sucia):");
                    String nuevoTipo = JOptionPane.showInputDialog("Nuevo tipo (Simple/Doble/Suite):");
                    double nuevoPrecio = Double.parseDouble(JOptionPane.showInputDialog("Nuevo precio por noche:"));
                    habit.setEstado(nuevoEstado);
                    habit.setTipo(nuevoTipo);
                    habit.setPrecio(nuevoPrecio);
                    JOptionPane.showMessageDialog(null, "Habitación modificada.");
                    return;
                }
            }
        }
        JOptionPane.showMessageDialog(null, "Habitación no encontrada.");
    }

    public void mostrarResumen() {
        int libres = 0, ocupadas = 0, sucias = 0;
        double ganancia = 0;

        for (int piso = 0; piso < habitaciones.length; piso++) {
            for (int nume = 0; nume < habitaciones[piso].length; nume++) {
                Habitacion habit = habitaciones[piso][nume];
                switch (habit.getEstado()) {
                    case "Libre": libres++; break;
                    case "Ocupada": ocupadas++; ganancia += habit.getPrecio(); break;
                    case "Sucia": sucias++; break;
                }
            }
        }

        int total = libres + ocupadas + sucias;
        String resumen = "Resumen del Hotel:\n\n";
        resumen += "Libres: " + libres + " (" + (libres * 10 / total) + "%)\n";
        resumen += "Ocupadas: " + ocupadas + " (" + (ocupadas * 10 / total) + "%)\n";
        resumen += "Sucias: " + sucias + " (" + (sucias * 10 / total) + "%)\n";
        resumen += "Ganancia actual: $" + ganancia;

        JOptionPane.showMessageDialog(null, resumen);
    }
}