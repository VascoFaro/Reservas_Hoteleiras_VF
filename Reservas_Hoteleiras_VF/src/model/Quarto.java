// ===== model/Quarto.java =====
package model;

public class Quarto {
    private int id;
    private int numero;
    private int capacidade;
    private boolean estaOcupado;

    public Quarto() {
    }

    public Quarto(int id, int numero, int capacidade, boolean estaOcupado) {
        this.id = id;
        this.numero = numero;
        this.capacidade = capacidade;
        this.estaOcupado = estaOcupado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public boolean isEstaOcupado() {
        return estaOcupado;
    }

    public void setEstaOcupado(boolean estaOcupado) {
        this.estaOcupado = estaOcupado;
    }

    // FP-0001
    public String toCsv() {
        return id + "," + numero + "," + capacidade + "," + estaOcupado;
    }

    // FP-0018
    public String toStringDetalhado() {
        String estado = estaOcupado ? "OCUPADO" : "LIVRE";
        return "ID: " + id + " | Número: " + numero + " | Capacidade: " + capacidade + " | Estado: " + estado;
    }
}
