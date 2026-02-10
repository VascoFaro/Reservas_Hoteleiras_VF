// ===== menu/MenuUsers.java =====
package menu;

import java.util.Scanner;

import model.User;
import service.UserService;

public class MenuUsers {
    private Scanner scanner;
    private UserService userService;
    private boolean isAdmin;

    public MenuUsers(Scanner scanner, UserService userService, boolean isAdmin) {
        this.scanner = scanner;
        this.userService = userService;
        this.isAdmin = isAdmin;
    }

    // FP-0010
    // FP-0017
    // FP-0018
    public void executar() {
        if (!isAdmin) {
            System.out.println("Acesso negado. (Apenas admin)");
            return;
        }

        int opcao = -1;
        while (opcao != 0) {
            System.out.println();
            System.out.println("=== MENU UTILIZADORES (ADMIN) ===");
            System.out.println("1 - Listar todos os utilizadores");
            System.out.println("2 - Listar utilizadores com reservas presentes/futuras");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");

            opcao = lerInteiro();

            if (opcao == 1) {
                listarTodos();
            } else if (opcao == 2) {
                listarComReservas();
            } else if (opcao == 0) {
                System.out.println("A voltar ao menu principal.");
            } else {
                System.out.println("Erro: opção inválida.");
            }
        }
    }

    // FP-0017
    // FP-0018
    private void listarTodos() {
        User[] users = userService.listarUsers();
        if (users.length == 0) {
            System.out.println("Não há utilizadores.");
            return;
        }

        int i = 0;
        while (i < users.length) {
            if (users[i] != null) {
                System.out.println(users[i].toString());
            }
            i++;
        }
    }

    // FP-0014
    // FP-0017
    // FP-0018
    private void listarComReservas() {
        String[] resumo = userService.listarResumoUsersComReservasPresentesOuFuturas();
        if (resumo.length == 0) {
            System.out.println("Não há utilizadores com reservas presentes ou futuras.");
            return;
        }

        int i = 0;
        while (i < resumo.length) {
            if (resumo[i] != null) {
                System.out.println(resumo[i]);
            }
            i++;
        }
    }

    // FP-0017
    private int lerInteiro() {
        String texto = scanner.nextLine();
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException ex) {
            return -999999;
        }
    }
}
