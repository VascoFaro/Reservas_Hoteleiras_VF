// ===== repository/QuartoRepository.java =====
package repository;

import model.Quarto;

public class QuartoRepository {
    private Quarto[] quartos;
    private int total;

    public QuartoRepository(int capacidadeMaxima) {
        quartos = new Quarto[capacidadeMaxima];
        total = 0;
    }

    // FP-0001
    // FP-0017
    public boolean adicionar(Quarto quarto) {
        if (quarto == null) {
            return false;
        }
        if (total >= quartos.length) {
            return false;
        }
        quartos[total] = quarto;
        total++;
        return true;
    }

    // FP-0011
    public Quarto[] listarTodos() {
        Quarto[] copia = new Quarto[total];
        int i = 0;
        while (i < total) {
            copia[i] = quartos[i];
            i++;
        }
        return copia;
    }

    // FP-0011
    public int getTotal() {
        return total;
    }

    // FP-0011
    // FP-0017
    public Quarto procurarPorId(int id) {
        int i = 0;
        while (i < total) {
            if (quartos[i] != null && quartos[i].getId() == id) {
                return quartos[i];
            }
            i++;
        }
        return null;
    }

    // FP-0011
    // FP-0017
    public Quarto procurarPorNumero(int numero) {
        int i = 0;
        while (i < total) {
            if (quartos[i] != null && quartos[i].getNumero() == numero) {
                return quartos[i];
            }
            i++;
        }
        return null;
    }
}
