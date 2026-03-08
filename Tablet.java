package todopc;

public class Tablet extends Equipo {

    private String tamanoPantalla;
    private String tipoPantalla;
    private String sistemaOperativo;

    public Tablet(String fabricante, String modelo, String microprocesador,
                  String tamanoPantalla, String tipoPantalla, String memoria, String sistemaOperativo) {


        super(fabricante, modelo, microprocesador, memoria);

        this.tamanoPantalla = tamanoPantalla;
        this.tipoPantalla = tipoPantalla;
        this.sistemaOperativo = sistemaOperativo;
    }

    public String mostrarinfo() {

        return "----- TABLET -----" +
                "\nFabricante: " + fabricante +
                "\nModelo: " + modelo +
                "\nMicroprocesador: " + microprocesador +
                "\nTamaño de pantalla: " + tamanoPantalla +
                "\nTipo de pantalla: " + tipoPantalla +
                "\nMemoria: " + memoria +
                "\nSistema Operativo: " + sistemaOperativo;
    }
}