package todopc;

public class Laptop extends Equipo {

    private String tamanoPantalla;
    private String capacidadDiscoDuro;

    public Laptop(String fabricante, String modelo, String microprocesador,
                  String memoria, String tamanoPantalla, String capacidadDiscoDuro) {

        super(fabricante, modelo, microprocesador, memoria);


        this.tamanoPantalla = tamanoPantalla;
        this.capacidadDiscoDuro = capacidadDiscoDuro;
    }

    public String mostrarinfo() {

        return "----- LAPTOP -----" +
                "\nFabricante: " + fabricante +
                "\nModelo: " + modelo +
                "\nMicroprocesador: " + microprocesador +
                "\nMemoria: " + memoria +
                "\nTamaño de pantalla: " + tamanoPantalla +
                "\nCapacidad de disco duro: " + capacidadDiscoDuro;
    }
}