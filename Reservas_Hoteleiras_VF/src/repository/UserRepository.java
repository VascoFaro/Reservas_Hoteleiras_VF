// ===== repository/UserRepository.java =====
package repository;

import model.User;

public class UserRepository {
    private User[] users;
    private int total;

    public UserRepository(int capacidadeMaxima) {
        users = new User[capacidadeMaxima];
        total = 0;
    }

    // FP-0017
    public boolean adicionar(User user) {
        if (user == null) {
            return false;
        }
        if (total >= users.length) {
            return false;
        }
        users[total] = user;
        total++;
        return true;
    }

    // FP-0017
    public int getTotal() {
        return total;
    }

    // FP-0017
    public User[] listarTodos() {
        User[] copia = new User[total];
        int i = 0;
        while (i < total) {
            copia[i] = users[i];
            i++;
        }
        return copia;
    }

    // FP-0017
    public User procurarPorEmail(String email) {
        if (email == null) {
            return null;
        }
        int i = 0;
        while (i < total) {
            if (users[i] != null && email.equalsIgnoreCase(users[i].getEmail())) {
                return users[i];
            }
            i++;
        }
        return null;
    }

    // FP-0017
    public User procurarPorId(int id) {
        int i = 0;
        while (i < total) {
            if (users[i] != null && users[i].getId() == id) {
                return users[i];
            }
            i++;
        }
        return null;
    }

    // FP-0017
    public int proximoId() {
        int maior = 0;
        int i = 0;
        while (i < total) {
            if (users[i] != null && users[i].getId() > maior) {
                maior = users[i].getId();
            }
            i++;
        }
        return maior + 1;
    }
}
