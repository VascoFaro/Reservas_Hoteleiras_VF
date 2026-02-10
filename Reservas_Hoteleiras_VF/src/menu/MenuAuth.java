// ===== menu/MenuAuth.java =====
package menu;

import java.util.Scanner;

import model.User;
import service.AuthService;
import service.HospedeService;
import service.QuartoService;
import service.ReservaService;
import service.UserService;

public class MenuAuth {
    private Scanner scanner;
    private AuthService authService;

    private QuartoService quartoService;
    private HospedeService hospedeService;
    private ReservaService reservaService;
    private UserService userService;

    public MenuAuth(Scanner scanner, AuthService authService,
                    QuartoService quartoService, HospedeService hospedeService,
                    ReservaService reservaService, UserService userService) {
        this.scanner = scanner;
        this.authService = authService;
        this.quartoService = quartoService;
        this.hospedeService = hospedeService;
        this.reservaService = reservaService;
        this.userService = userService;
    }

    // FP-0010
    // FP-0017
    // FP-0018
    public void executar() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println();
            System.out.println("=== ENTRADA NO SISTEMA ===");
            System.out.println("1 - Login");
            System.out.println("2 - Criar conta (hóspede)");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = lerInteiro();

            if (opcao == 1) {
                fazerLogin();
            } else if (opcao == 2) {
                criarConta();
            } else if (opcao == 0) {
                System.out.println("A sair...");
            } else {
                System.out.println("Erro: opção inválida.");
            }
        }
    }

    // FP-0017
    // FP-0018
    private void fazerLogin() {
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String pass = scanner.nextLine();

        User u = authService.login(email, pass);
        if (u == null) {
            System.out.println("Erro: credenciais inválidas.");
            return;
        }

        System.out.println("Login com sucesso: " + (u.isAdmin() ? "ADMIN" : "HÓSPEDE"));
        MenuPrincipal menu = new MenuPrincipal(scanner, quartoService, hospedeService, reservaService, userService, u);
        // FP-0010
        menu.executar();
    }

    // FP-0017
    // FP-0018
    private void criarConta() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Documento: ");
        String documento = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String pass = scanner.nextLine();

        String msg = authService.criarContaHospede(nome, documento, email, pass);
        System.out.println(msg);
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
