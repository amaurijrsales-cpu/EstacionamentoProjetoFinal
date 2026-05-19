package org.example;
import java.util.ArrayList;

public class Estacionamento {

    private ArrayList<Vaga>   vagas;          // Todas as vagas do local
    private ArrayList<Ticket> ticketsAbertos; // Tickets dos veículos estacionados
    private Tarifario         tarifario;      // Tabela de preços ativa

    public Estacionamento(int totalVagas, Tarifario tarifario) {
        this.tarifario      = tarifario;
        this.ticketsAbertos = new ArrayList<>();
        this.vagas          = new ArrayList<>();

        for (int i = 1; i <= totalVagas; i++) {
            vagas.add(new Vaga(i));
        }
    }
    public void registrarEntrada(Veiculo carro) {
        for (Ticket t : ticketsAbertos) {
            if (t.getCarro().getPlaca().equalsIgnoreCase(carro.getPlaca())) {
                System.out.println("⚠  Veículo " + carro.getPlaca() + " já está estacionado!");
                return;
            }
        }
        Vaga vagaLivre = null;
        for (Vaga v : vagas) {
            if (!v.isOcupada()) {
                vagaLivre = v;
                break;
            }
        }

        if (vagaLivre == null) {
            System.out.println("⚠  Estacionamento LOTADO! Não há vagas disponíveis.");
            return;
        }
        vagaLivre.estacionar(carro);
        Ticket ticket = new Ticket(carro);
        ticketsAbertos.add(ticket);

        System.out.println("✔  Entrada registrada!");
        System.out.printf("   Veículo : %s%n", carro);
        System.out.printf("   Vaga    : %d%n", vagaLivre.getNumero());
        System.out.printf("   Entrada : %s%n", ticket.getHoraEntrada());
    }
    public void registrarSaida(String placa) {
        Ticket ticketEncontrado = null;
        for (Ticket t : ticketsAbertos) {
            if (t.getCarro().getPlaca().equalsIgnoreCase(placa)) {
                ticketEncontrado = t;
                break;
            }
        }

        if (ticketEncontrado == null) {
            System.out.println("⚠  Nenhum veículo com placa " + placa + " encontrado.");
            return;
        }
        for (Vaga v : vagas) {
            if (v.isOcupada() &&
                    v.getVeiculoEstacionado().getPlaca().equalsIgnoreCase(placa)) {
                v.liberar();
                break;
            }
        }
        ticketEncontrado.registrarSaida();
        int    horas = ticketEncontrado.calcularTempoEmHoras();
        double valor = tarifario.calcularValor(horas);
        ticketsAbertos.remove(ticketEncontrado);

        System.out.println("✔  Saída registrada!");
        System.out.printf("   Veículo : %s%n", ticketEncontrado.getCarro());
        System.out.printf("   Entrada : %s%n", ticketEncontrado.getHoraEntrada());
        System.out.printf("   Saída   : %s%n", ticketEncontrado.getHoraSaida());
        System.out.printf("   Tempo   : %d hora(s)%n", horas);
        System.out.printf("   Total   : R$ %.2f%n", valor);
    }
    public void exibirVagasLivres() {
        System.out.println("── Vagas Livres ───────────────────────────");
        int livres = 0;
        for (Vaga v : vagas) {
            if (!v.isOcupada()) {
                System.out.println("   " + v);
                livres++;
            }
        }
        if (livres == 0) {
            System.out.println("   Nenhuma vaga livre no momento.");
        }
        System.out.println("   Total livre: " + livres + "/" + vagas.size());
        System.out.println("───────────────────────────────────────────");
    }
    public void exibirTodasVagas() {
        System.out.println("── Todas as Vagas ─────────────────────────");
        for (Vaga v : vagas) {
            System.out.println("   " + v);
        }
        System.out.println("───────────────────────────────────────────");
    }
    public Tarifario getTarifario() { return tarifario; }
}
