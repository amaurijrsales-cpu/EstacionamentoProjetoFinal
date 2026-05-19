package org.example;

public class Tarifario {

    private double valorHora;    // Preço por hora
    private double valorDiaria;  // Preço por dia  (24 h)
    private double valorSemana;  // Preço por semana (7 dias)
    private double valorMes;     // Preço por mês  (30 dias)

    public Tarifario(double valorHora, double valorDiaria,
                     double valorSemana, double valorMes) {
        this.valorHora   = valorHora;
        this.valorDiaria = valorDiaria;
        this.valorSemana = valorSemana;
        this.valorMes    = valorMes;
    }

    public double calcularValor(int totalHoras) {
        if (totalHoras < 1) totalHoras = 1;

        double total = 0.0;
        int horas = totalHoras;

        int meses   = horas / 720;
        horas       = horas % 720;

        int semanas = horas / 168;
        horas       = horas % 168;

        int dias    = horas / 24;
        horas       = horas % 24;

        total += meses   * valorMes;
        total += semanas * valorSemana;
        total += dias    * valorDiaria;
        total += horas   * valorHora;

        return total;
    }
    public double getValorHora()    { return valorHora; }
    public double getValorDiaria()  { return valorDiaria; }
    public double getValorSemana()  { return valorSemana; }
    public double getValorMes()     { return valorMes; }

    public void setValorHora(double valorHora)       { this.valorHora   = valorHora; }
    public void setValorDiaria(double valorDiaria)   { this.valorDiaria = valorDiaria; }
    public void setValorSemana(double valorSemana)   { this.valorSemana = valorSemana; }
    public void setValorMes(double valorMes)         { this.valorMes    = valorMes; }

    // ── toString ─────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format(
                "Tabela de Preços:%n" +
                        "  Hora    : R$ %.2f%n" +
                        "  Diária  : R$ %.2f%n" +
                        "  Semana  : R$ %.2f%n" +
                        "  Mês     : R$ %.2f",
                valorHora, valorDiaria, valorSemana, valorMes);
    }
}
