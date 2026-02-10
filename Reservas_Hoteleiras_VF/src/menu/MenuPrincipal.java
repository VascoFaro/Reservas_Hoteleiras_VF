// ===== menu/MenuPrincipal.java =====
package menu;

import java.util.Scanner;

import model.User;
import service.HospedeService;
import service.QuartoService;
import service.ReservaService;
import service.UserService;

public class MenuPrincipal {
    private Scanner scanner;
    private QuartoService quartoService;
    private HospedeService hospedeService;
    private ReservaService reservaService;
    private UserService userService;

    private User userLogado;

    public MenuPrincipal(Scanner scanner, QuartoService quartoService, HospedeService hospedeService,
                         ReservaService reservaService, UserService userService, User userLogado) {
        this.scanner = scanner;
        this.quartoService = quartoService;
        this.hospedeService = hospedeService;
        this.reservaService = reservaService;
        this.userService = userService;
        this.userLogado = userLogado;
    }

    // FP-0010
    // FP-0017
    // FP-0018
    public void executar() {
        boolean isAdmin = (userLogado != null && userLogado.isAdmin());

        MenuQuartos menuQuartos = new MenuQuartos(scanner, quartoService, reservaService, isAdmin);
        MenuHospedes menuHospedes = new MenuHospedes(scanner, hospedeService, isAdmin);
        MenuReservas menuReservas = new MenuReservas(scanner, reservaService, isAdmin, userLogado);
        MenuUsers menuUsers = new MenuUsers(scanner, userService, isAdmin);

        int opcao = -1;
        while (opcao != 0) {
            System.out.println();
            System.out.println("=== MENU PRINCIPAL (" + (isAdmin ? "ADMIN" : "HÓSPEDE") + ") ===");
            System.out.println("1 - Quartos");
            if (isAdmin) {
                System.out.println("2 - Hóspedes");
                System.out.println("3 - Reservas");
                System.out.println("4 - Utilizadores");
            } else {
                System.out.println("2 - Reservas");
            }
            System.out.println("0 - Logout");

            System.out.print("Opção: ");
            opcao = lerInteiro();

            if (opcao == 1) {
                menuQuartos.executar();
            } else if (opcao == 2) {
                if (isAdmin) {
                    menuHospedes.executar();
                } else {
                    menuReservas.executar();
                }
            } else if (opcao == 3 && isAdmin) {
                menuReservas.executar();
            } else if (opcao == 4 && isAdmin) {
                menuUsers.executar();
            } else if (opcao == 0) {
                System.out.println("Logout efetuado.");
            } else {
                System.out.println("Erro: opção inválida.");
            }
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
