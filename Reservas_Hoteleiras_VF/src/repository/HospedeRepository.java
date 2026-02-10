// ===== repository/HospedeRepository.java =====
package repository;

import model.Hospede;

public class HospedeRepository {
    private Hospede[] hospedes;
    private int total;

    public HospedeRepository(int capacidadeMaxima) {
        hospedes = new Hospede[capacidadeMaxima];
        total = 0;
    }

    // FP-0002
    // FP-0012
    // FP-0017
    public boolean adicionar(Hospede hospede) {
        if (hospede == null) {
            return false;
        }
        if (total >= hospedes.length) {
            return false;
        }
        hospedes[total] = hospede;
        total++;
        return true;
    }

    // FP-0012
    public Hospede[] listarTodos() {
        Hospede[] copia = new Hospede[total];
        int i = 0;
        while (i < total) {
            copia[i] = hospedes[i];
            i++;
        }
        return copia;
    }

    // FP-0012
    public int getTotal() {
        return total;
    }

    // FP-0012
    // FP-0017
    public Hospede procurarPorId(int id) {
        int i = 0;
        while (i < total) {
            if (hospedes[i] != null && hospedes[i].getId() == id) {
                return hospedes[i];
            }
            i++;
        }
        return null;
    }

    // FP-0002
    // FP-0012
    // FP-0017
    public Hospede procurarPorDocumento(String documento) {
        if (documento == null) {
            return null;
        }
        int i = 0;
        while (i < total) {
            if (hospedes[i] != null && documento.equalsIgnoreCase(hospedes[i].getDocumento())) {
                return hospedes[i];
            }
            i++;
        }
        return null;
    }

    // FP-0012
    // FP-0017
    public boolean atualizar(Hospede hospedeAtualizado) {
        if (hospedeAtualizado == null) {
            return false;
        }
        int i = 0;
        while (i < total) {
            if (hospedes[i] != null && hospedes[i].getId() == hospedeAtualizado.getId()) {
                hospedes[i] = hospedeAtualizado;
                return true;
            }
            i++;
        }
        return false;
    }

    // FP-0017
    public int proximoId() {
        int maior = 0;
        int i = 0;
        while (i < total) {
            if (hospedes[i] != null && hospedes[i].getId() > maior) {
                maior = hospedes[i].getId();
            }
            i++;
        }
        return maior + 1;
    }
}
