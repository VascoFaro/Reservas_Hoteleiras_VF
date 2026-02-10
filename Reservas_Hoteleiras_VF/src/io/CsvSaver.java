// ===== io/CsvSaver.java =====
package io;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import model.Hospede;
import model.Reserva;
import model.User;
import repository.HospedeRepository;
import repository.ReservaRepository;
import repository.UserRepository;

public class CsvSaver {

    // FP-0005
    // FP-0017
    public void guardarHospedes(String caminho, HospedeRepository repo) {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(caminho, false));
            Hospede[] hospedes = repo.listarTodos();
            int i = 0;
            while (i < hospedes.length) {
                if (hospedes[i] != null) {
                    bw.write(hospedes[i].toCsv());
                    bw.newLine();
                }
                i++;
            }
        } catch (IOException ex) {
            // não trava
        } finally {
            fechar(bw);
        }
    }

    // FP-0005
    // FP-0017
    public void guardarReservas(String caminho, ReservaRepository repo) {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(caminho, false));
            Reserva[] reservas = repo.listarTodos();
            int i = 0;
            while (i < reservas.length) {
                if (reservas[i] != null) {
                    bw.write(reservas[i].toCsv());
                    bw.newLine();
                }
                i++;
            }
        } catch (IOException ex) {
            // não trava
        } finally {
            fechar(bw);
        }
    }

    // FP-0005
    // FP-0017
    public void guardarUsers(String caminho, UserRepository repo) {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(caminho, false));
            User[] users = repo.listarTodos();
            int i = 0;
            while (i < users.length) {
                if (users[i] != null) {
                    bw.write(users[i].toCsv());
                    bw.newLine();
                }
                i++;
            }
        } catch (IOException ex) {
            // não trava
        } finally {
            fechar(bw);
        }
    }

    // FP-0017
    private void fechar(BufferedWriter bw) {
        if (bw != null) {
            try {
                bw.close();
            } catch (IOException ex) {
                // ignorar
            }
        }
    }
}
