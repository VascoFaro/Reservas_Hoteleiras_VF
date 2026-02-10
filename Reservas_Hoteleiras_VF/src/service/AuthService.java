// ===== service/AuthService.java =====
package service;

import model.Hospede;
import model.User;
import repository.HospedeRepository;
import repository.UserRepository;

public class AuthService {
    private UserRepository userRepo;
    private HospedeRepository hospedeRepo;

    public AuthService(UserRepository userRepo, HospedeRepository hospedeRepo) {
        this.userRepo = userRepo;
        this.hospedeRepo = hospedeRepo;
    }

    // FP-0017
    // FP-0018
    public void garantirAdminPadraoSeNecessario() {
        User admin = procurarAdminExistente();
        if (admin != null) {
            return;
        }

        Hospede hospedeAdmin = hospedeRepo.procurarPorDocumento("ADMIN");
        if (hospedeAdmin == null) {
            hospedeAdmin = new Hospede();
            hospedeAdmin.setId(hospedeRepo.proximoId());
            hospedeAdmin.setNome("Administrador");
            hospedeAdmin.setDocumento("ADMIN");
            hospedeRepo.adicionar(hospedeAdmin);
        }

        User u = new User();
        u.setId(userRepo.proximoId());
        u.setIdHospede(hospedeAdmin.getId());
        u.setEmail("admin@hotel.pt");
        u.setPassword("1234");
        u.setAdmin(true);
        userRepo.adicionar(u);
    }

    // FP-0017
    private User procurarAdminExistente() {
        User[] users = userRepo.listarTodos();
        int i = 0;
        while (i < users.length) {
            if (users[i] != null && users[i].isAdmin()) {
                return users[i];
            }
            i++;
        }
        return null;
    }

    // FP-0017
    // FP-0018
    public User login(String email, String password) {
        if (email == null || email.trim().isEmpty()) {
            return null;
        }
        if (password == null) {
            return null;
        }

        User u = userRepo.procurarPorEmail(email.trim());
        if (u == null) {
            return null;
        }
        if (!password.equals(u.getPassword())) {
            return null;
        }
        return u;
    }

    // FP-0017
    // FP-0018
    public String criarContaHospede(String nome, String documento, String email, String password) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: nome é obrigatório.";
        }
        if (documento == null || documento.trim().isEmpty()) {
            return "Erro: documento é obrigatório.";
        }
        if (email == null || email.trim().isEmpty()) {
            return "Erro: email é obrigatório.";
        }
        if (password == null || password.trim().isEmpty()) {
            return "Erro: password é obrigatória.";
        }

        User existenteEmail = userRepo.procurarPorEmail(email.trim());
        if (existenteEmail != null) {
            return "Erro: já existe conta com esse email.";
        }

        Hospede hospede = hospedeRepo.procurarPorDocumento(documento.trim());
        if (hospede == null) {
            hospede = new Hospede();
            hospede.setId(hospedeRepo.proximoId());
            hospede.setNome(nome.trim());
            hospede.setDocumento(documento.trim());

            boolean okH = hospedeRepo.adicionar(hospede);
            if (!okH) {
                return "Erro: limite de hóspedes atingido.";
            }
        }

        User novo = new User();
        novo.setId(userRepo.proximoId());
        novo.setIdHospede(hospede.getId());
        novo.setEmail(email.trim());
        novo.setPassword(password);
        novo.setAdmin(false);

        boolean okU = userRepo.adicionar(novo);
        if (!okU) {
            return "Erro: limite de utilizadores atingido.";
        }

        return "Sucesso: conta criada. Já pode fazer login.";
    }
}
