package org.example;

public class Veiculo {

    private String placa;   // Identificador único do carro
    private String modelo;  // Nome e modelo do carro


    public Veiculo(String placa, String modelo) {
        this.placa  = placa;
        this.modelo = modelo;
    }

        public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

        @Override
    public String toString() {
        return modelo + " [" + placa + "]";
    }
}
