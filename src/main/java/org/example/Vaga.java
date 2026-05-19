package org.example;

public class Vaga {

    private int     numero;              // Identificação numérica da vaga
    private boolean ocupada;             // true = ocupada | false = livre
    private Veiculo veiculoEstacionado;  // Veículo atualmente na vaga

    public Vaga(int numero) {
        this.numero  = numero;
        this.ocupada = false;
        this.veiculoEstacionado = null;
    }


    public void estacionar(Veiculo carro) {
        this.veiculoEstacionado = carro;
        this.ocupada = true;
    }


    public void liberar() {
        this.veiculoEstacionado = null;
        this.ocupada = false;
    }

    public int getNumero() {
        return numero;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public Veiculo getVeiculoEstacionado() {
        return veiculoEstacionado;
    }

    @Override
    public String toString() {
        if (ocupada) {
            return "Vaga " + numero + " → OCUPADA  | " + veiculoEstacionado;
        }
        return "Vaga " + numero + " → LIVRE";
    }
}
