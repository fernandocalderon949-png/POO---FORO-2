package com.mycompany.clasemain;

import javax.swing.JOptionPane;
import java.util.ArrayList;

// Clase base Equipo
class Equipo {
    String fabricante;
    String modelo;

    public Equipo(String fabricante, String modelo) {
        this.fabricante = fabricante;
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "fabricante: " + fabricante + " | Modelo: " + modelo;
    }
}

// Se añadieron las tres subclases
class Desktop extends Equipo {
    String torre;
    public Desktop(String fabricante, String modelo, String torre) {
        super(fabricante, modelo);
        this.torre = torre;
    }
    @Override
    public String toString() {
        return "[Desktop] " + super.toString() + " | Torre: " + torre;
    }
}

class Laptop extends Equipo {
    int tamaniopantalla;
    public Laptop(String fabricante, String modelo, int tamaniopantalla) {
        super(fabricante, modelo);
        this.tamaniopantalla = tamaniopantalla;
    }
    @Override
    public String toString() {
        return "[Laptop] " + super.toString() + " | Pantalla: " + tamaniopantalla + " pulgadas";
    }
}

class Tablet extends Equipo {
    double pulgadas;
    public Tablet(String fabricante, String modelo, double pulgadas) {
        super(fabricante, modelo);
        this.pulgadas = pulgadas;
    }
    @Override
    public String toString() {
        return "[Tablet] " + super.toString() + " | Pantalla: " + pulgadas + " pulgadas";
    }
}

public class Clasemain {

    public static void main(String[] args) {
        ArrayList<Equipo> inventario = new ArrayList<>();
        int opcion = 0;

        do {
            try {
                String menu = "--- MENU ---\n"
                            + "1. Registrar Desktop\n"
                            + "2. Registrar Laptop\n"
                            + "3. Registrar Tablet\n"
                            + "4. Ver Equipos\n"
                            + "5. Salir\n"
                            + "Seleccione una opción:";
                
                String input = JOptionPane.showInputDialog(menu);
                if (input == null) break; 
                
                opcion = Integer.parseInt(input);

                if (opcion >= 1 && opcion <= 3) {
                    String fabricante = JOptionPane.showInputDialog("Ingrese Fabricante:");
                    String modelo = JOptionPane.showInputDialog("Ingrese Modelo:");

                    switch (opcion) {
                        case 1:
                            String torre = JOptionPane.showInputDialog("Tipo de torre:");
                            inventario.add(new Desktop(fabricante, modelo, torre));
                            break;
                        case 2:
                            int tamañopantalla = Integer.parseInt(JOptionPane.showInputDialog("Tamaño pantalla (pulgadas):"));
                            inventario.add(new Laptop(fabricante, modelo, tamañopantalla));
                            break;
                        case 3:
                            double pulgadas = Double.parseDouble(JOptionPane.showInputDialog("Tamaño pantalla (pulgadas):"));
                            inventario.add(new Tablet(fabricante, modelo, pulgadas));
                            break;
                    }
                    JOptionPane.showMessageDialog(null, "Equipo registrado con éxito.");
                } else if (opcion == 4) {
                    if (inventario.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "El inventario está vacío.");
                    } else {
                        StringBuilder reporte = new StringBuilder("--- EQUIPOS REGISTRADOS ---\n");
                        for (Equipo e : inventario) {
                            reporte.append(e.toString()).append("\n");
                        }
                        JOptionPane.showMessageDialog(null, reporte.toString());
                    }
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese una opción válida.");
            }
        } while (opcion != 5);
    }
}

