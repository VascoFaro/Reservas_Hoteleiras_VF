// ===== repository/ReservaRepository.java =====
package repository;

import model.Reserva;

public class ReservaRepository {
    private Reserva[] reservas;
    private int total;

    public ReservaRepository(int capacidadeMaxima) {
        reservas = new Reserva[capacidadeMaxima];
        total = 0;
    }

    // FP-0003
    // FP-0017
    public boolean adicionar(Reserva reserva) {
        if (reserva == null) {
            return false;
        }
        if (total >= reservas.length) {
            return false;
        }
        reservas[total] = reserva;
        total++;
        return true;
    }

    // FP-0014
    public Reserva[] listarTodos() {
        Reserva[] copia = new Reserva[total];
        int i = 0;
        while (i < total) {
            copia[i] = reservas[i];
            i++;
        }
        return copia;
    }

    // FP-0014
    public int getTotal() {
        return total;
    }

    // FP-0014
    // FP-0017
    public Reserva procurarPorId(int id) {
        int i = 0;
        while (i < total) {
            if (reservas[i] != null && reservas[i].getId() == id) {
                return reservas[i];
            }
            i++;
        }
        return null;
    }

    // FP-0014
    public Reserva[] listarPorQuarto(int idQuarto) {
        int cont = 0;
        int i = 0;
        while (i < total) {
            if (reservas[i] != null && reservas[i].getIdQuarto() == idQuarto) {
                cont++;
            }
            i++;
        }

        Reserva[] resultado = new Reserva[cont];
        int j = 0;
        i = 0;
        while (i < total) {
            if (reservas[i] != null && reservas[i].getIdQuarto() == idQuarto) {
                resultado[j] = reservas[i];
                j++;
            }
            i++;
        }
        return resultado;
    }

    // FP-0014
    public Reserva[] listarPorHospede(int idHospede) {
        int cont = 0;
        int i = 0;
        while (i < total) {
            if (reservas[i] != null && reservas[i].getIdHospede() == idHospede) {
                cont++;
            }
            i++;
        }

        Reserva[] resultado = new Reserva[cont];
        int j = 0;
        i = 0;
        while (i < total) {
            if (reservas[i] != null && reservas[i].getIdHospede() == idHospede) {
                resultado[j] = reservas[i];
                j++;
            }
            i++;
        }
        return resultado;
    }

    // FP-0015
    // FP-0016
    // FP-0017
    public boolean atualizar(Reserva reservaAtualizada) {
        if (reservaAtualizada == null) {
            return false;
        }
        int i = 0;
        while (i < total) {
            if (reservas[i] != null && reservas[i].getId() == reservaAtualizada.getId()) {
                reservas[i] = reservaAtualizada;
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
            if (reservas[i] != null && reservas[i].getId() > maior) {
                maior = reservas[i].getId();
            }
            i++;
        }
        return maior + 1;
    }
}
