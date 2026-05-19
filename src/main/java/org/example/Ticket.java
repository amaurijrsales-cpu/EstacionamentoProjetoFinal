package org.example;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Ticket {

    private Veiculo       carro;        // Veículo associado ao ticket
    private LocalDateTime horaEntrada;  // Data/hora exata da entrada
    private LocalDateTime horaSaida;    // Data/hora exata da saída

    public Ticket(Veiculo carro) {
        this.carro       = carro;
        this.horaEntrada = LocalDateTime.now();
        this.horaSaida   = null; // Ainda não saiu
    }

    public void registrarSaida() {
        this.horaSaida = LocalDateTime.now();
    }

    public int calcularTempoEmHoras() {
        if (horaSaida == null) {
            long minutos = ChronoUnit.MINUTES.between(horaEntrada, LocalDateTime.now());
            return (int) Math.max(1, (int) Math.ceil(minutos / 60.0));
        }
        long minutos = ChronoUnit.MINUTES.between(horaEntrada, horaSaida);
        return (int) Math.max(1, (int) Math.ceil(minutos / 60.0));
    }

    public Veiculo       getCarro()       { return carro; }
    public LocalDateTime getHoraEntrada() { return horaEntrada; }
    public LocalDateTime getHoraSaida()   { return horaSaida; }

    @Override
    public String toString() {
        String saida = (horaSaida != null) ? horaSaida.toString() : "Em andamento";
        return String.format(
                "Ticket | Veículo: %s | Entrada: %s | Saída: %s",
                carro, horaEntrada, saida);
    }
}