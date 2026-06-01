package modelo;

public class veiculo {
       private String placa;
    private String modelo;
    private int ano;
    private String fabricante;
    private String cor;

    public veiculo(String placa, String modelo,
                    int ano, String fabricante, String cor) {

        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.fabricante = fabricante;
        this.cor = cor;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public String getFabricante() {
        return fabricante;
    }

    public String getCor() {
        return cor;
    }
    
}
