/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package todopc;

class Desktop extends Equipo {

    private String tarjetaGrafica;
    private String tamanoTorre;
    private String capacidadDisco;

    public Desktop(String fabricante, String modelo, String microprocesador, String memoria,
                   String tarjetaGrafica, String tamanoTorre, String capacidadDisco) {

        super(fabricante, modelo, microprocesador, memoria);

        this.tarjetaGrafica = tarjetaGrafica;
        this.tamanoTorre = tamanoTorre;
        this.capacidadDisco = capacidadDisco;
    }

    public String mostrarinfo() {

        return "----- DESKTOP -----" +
               "\nFabricante: " + fabricante +
               "\nModelo: " + modelo +
               "\nMicroprocesador: " + microprocesador +
               "\nMemoria: " + memoria +
               "\nTarjeta Grafica: " + tarjetaGrafica +
               "\nTamaño de Torre: " + tamanoTorre +
               "\nCapacidad de Disco: " + capacidadDisco;
    }
}
