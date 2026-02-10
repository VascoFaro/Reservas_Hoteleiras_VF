// ===== service/UserService.java =====
package service;

import model.Hospede;
import model.Reserva;
import model.User;
import repository.HospedeRepository;
import repository.ReservaRepository;
import repository.UserRepository;

import java.time.LocalDate;

public class UserService {
    private UserRepository userRepo;
    private HospedeRepository hospedeRepo;
    private ReservaRepository reservaRepo;

    public UserService(UserRepository userRepo, HospedeRepository hospedeRepo, ReservaRepository reservaRepo) {
        this.userRepo = userRepo;
        this.hospedeRepo = hospedeRepo;
        this.reservaRepo = reservaRepo;
    }

    // FP-0017
    // FP-0018
    public User[] listarUsers() {
        return userRepo.listarTodos();
    }

    // FP-0014
    // FP-0017
    // FP-0018
    public String[] listarResumoUsersComReservasPresentesOuFuturas() {
        User[] users = userRepo.listarTodos();
        LocalDate hoje = LocalDate.now();

        int cont = 0;
        int i = 0;
        while (i < users.length) {
            User u = users[i];
            if (u != null && !u.isAdmin()) {
                if (temReservaPresenteOuFutura(u.getIdHospede(), hoje)) {
                    cont++;
                }
            }
            i++;
        }

        String[] resumo = new String[cont];
        int j = 0;
        i = 0;
        while (i < users.length) {
            User u = users[i];
            if (u != null && !u.isAdmin()) {
                if (temReservaPresenteOuFutura(u.getIdHospede(), hoje)) {
                    Hospede h = hospedeRepo.procurarPorId(u.getIdHospede());
                    String nome = (h == null) ? "Desconhecido" : h.getNome();
                    resumo[j] = u.getEmail() + " | " + nome + " | HospedeID: " + u.getIdHospede();
                    j++;
                }
            }
            i++;
        }

        return resumo;
    }

    // FP-0014
    // FP-0017
    private boolean temReservaPresenteOuFutura(int idHospede, LocalDate hoje) {
        Reserva[] reservas = reservaRepo.listarPorHospede(idHospede);
        int i = 0;
        while (i < reservas.length) {
            Reserva r = reservas[i];
            if (r != null) {
                LocalDate fim = LocalDate.parse(r.getDataFim());
                if (!fim.isBefore(hoje)) {
                    return true;
                }
            }
            i++;
        }
        return false;
    }
}
