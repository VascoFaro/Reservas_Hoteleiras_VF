// ===== menu/MenuReservas.java =====
package menu;

import java.util.Scanner;

import model.Reserva;
import model.User;
import service.ReservaService;

public class MenuReservas {
    private Scanner scanner;
    private ReservaService reservaService;
    private boolean isAdmin;
    private User userLogado;

    public MenuReservas(Scanner scanner, ReservaService reservaService, boolean isAdmin, User userLogado) {
        this.scanner = scanner;
        this.reservaService = reservaService;
        this.isAdmin = isAdmin;
        this.userLogado = userLogado;
    }

    // FP-0010
    // FP-0013
    // FP-0014
    // FP-0015
    // FP-0016
    // FP-0017
    // FP-0018
    public void executar() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println();
            System.out.println("=== MENU RESERVAS (" + (isAdmin ? "ADMIN" : "HÓSPEDE") + ") ===");

            if (isAdmin) {
                System.out.println("1 - Criar reserva (por documento do hóspede)");
                System.out.println("2 - Listar todas reservas");
                System.out.println("3 - Listar reservas por quarto (presentes ou futuras)");
                System.out.println("4 - Listar reservas por hóspede (documento) (presentes ou futuras)");
                System.out.println("5 - Editar reserva");
                System.out.println("6 - Cancelar reserva");
                System.out.println("0 - Voltar");
            } else {
                System.out.println("1 - Criar minha reserva (menor quarto disponível)");
                System.out.println("2 - Listar minhas reservas (presentes ou futuras)");
                System.out.println("3 - Cancelar minha reserva (por ID)");
                System.out.println("0 - Voltar");
            }

            System.out.print("Opção: ");
            opcao = lerInteiro();

            if (isAdmin) {
                if (opcao == 1) {
                    criarAdminPorDocumento();
                } else if (opcao == 2) {
                    listarTodas();
                } else if (opcao == 3) {
                    listarPorQuartoPresentesOuFuturas();
                } else if (opcao == 4) {
                    listarPorHospedeDocumentoPresentesOuFuturas();
                } else if (opcao == 5) {
                    editar();
                } else if (opcao == 6) {
                    cancelarAdmin();
                } else if (opcao == 0) {
                    System.out.println("A voltar ao menu principal.");
                } else {
                    System.out.println("Erro: opção inválida.");
                }
            } else {
                if (opcao == 1) {
                    criarMinha();
                } else if (opcao == 2) {
                    listarMinhasPresentesOuFuturas();
                } else if (opcao == 3) {
                    cancelarMinha();
                } else if (opcao == 0) {
                    System.out.println("A voltar ao menu principal.");
                } else {
                    System.out.println("Erro: opção inválida.");
                }
            }
        }
    }

    // FP-0013
    // FP-0006
    // FP-0007
    // FP-0008
    // FP-0017
    // FP-0018
    private void criarAdminPorDocumento() {
        System.out.print("Documento do hóspede: ");
        String doc = scanner.nextLine().trim();

        System.out.print("Número de hóspedes: ");
        int n = lerInteiro();

        System.out.print("Data início (YYYY-MM-DD): ");
        String ini = scanner.nextLine().trim();

        System.out.print("Data fim (YYYY-MM-DD): ");
        String fim = scanner.nextLine().trim();

        String msg = reservaService.criarReservaPorDocumentoHospede(doc, n, ini, fim);
        System.out.println(msg);
    }

    // FP-0013
    // FP-0006
    // FP-0007
    // FP-0008
    // FP-0017
    // FP-0018
    private void criarMinha() {
        if (userLogado == null) {
            System.out.println("Erro: utilizador não autenticado.");
            return;
        }

        System.out.print("Número de hóspedes: ");
        int n = lerInteiro();

        System.out.print("Data início (YYYY-MM-DD): ");
        String ini = scanner.nextLine().trim();

        System.out.print("Data fim (YYYY-MM-DD): ");
        String fim = scanner.nextLine().trim();

        String msg = reservaService.criarReservaParaHospedeId(userLogado.getIdHospede(), n, ini, fim);
        System.out.println(msg);
    }

    // FP-0014
    // FP-0018
    private void listarTodas() {
        Reserva[] reservas = reservaService.listarReservasTodas();
        if (reservas.length == 0) {
            System.out.println("Não há reservas.");
            return;
        }
        int i = 0;
        while (i < reservas.length) {
            if (reservas[i] != null) {
                System.out.println(reservas[i].toString());
            }
            i++;
        }
    }

    // FP-0014
    // FP-0017
    // FP-0018
    private void listarPorQuartoPresentesOuFuturas() {
        System.out.print("Número do quarto: ");
        int numero = lerInteiro();

        Reserva[] reservas = reservaService.listarReservasPorQuartoNumeroPresentesOuFuturas(numero);
        if (reservas.length == 0) {
            System.out.println("Não há reservas presentes ou futuras para esse quarto (ou quarto não existe).");
            return;
        }
        int i = 0;
        while (i < reservas.length) {
            if (reservas[i] != null) {
                System.out.println(reservas[i].toString());
            }
            i++;
        }
    }

    // FP-0014
    // FP-0017
    // FP-0018
    private void listarPorHospedeDocumentoPresentesOuFuturas() {
        System.out.print("Documento do hóspede: ");
        String doc = scanner.nextLine().trim();

        Reserva[] reservas = reservaService.listarReservasPorDocumentoHospedePresentesOuFuturas(doc);
        if (reservas.length == 0) {
            System.out.println("Não há reservas presentes ou futuras para esse hóspede (ou hóspede não existe).");
            return;
        }
        int i = 0;
        while (i < reservas.length) {
            if (reservas[i] != null) {
                System.out.println(reservas[i].toString());
            }
            i++;
        }
    }

    // FP-0014
    // FP-0017
    // FP-0018
    private void listarMinhasPresentesOuFuturas() {
        if (userLogado == null) {
            System.out.println("Erro: utilizador não autenticado.");
            return;
        }

        Reserva[] reservas = reservaService.listarReservasPorHospedeIdPresentesOuFuturas(userLogado.getIdHospede());
        if (reservas.length == 0) {
            System.out.println("Não há reservas presentes ou futuras.");
            return;
        }
        int i = 0;
        while (i < reservas.length) {
            if (reservas[i] != null) {
                System.out.println(reservas[i].toString());
            }
            i++;
        }
    }

    // FP-0015
    // FP-0006
    // FP-0007
    // FP-0008
    // FP-0017
    // FP-0018
    private void editar() {
        System.out.print("ID da reserva: ");
        int id = lerInteiro();

        System.out.print("Novo número de hóspedes: ");
        int n = lerInteiro();

        System.out.print("Nova data início (YYYY-MM-DD): ");
        String ini = scanner.nextLine().trim();

        System.out.print("Nova data fim (YYYY-MM-DD): ");
        String fim = scanner.nextLine().trim();

        String msg = reservaService.editarReserva(id, n, ini, fim);
        System.out.println(msg);
    }

    // FP-0016
    // FP-0017
    // FP-0018
    private void cancelarAdmin() {
        System.out.print("ID da reserva: ");
        int id = lerInteiro();
        String msg = reservaService.cancelarReserva(id);
        System.out.println(msg);
    }

    // FP-0016
    // FP-0017
    // FP-0018
    private void cancelarMinha() {
        if (userLogado == null) {
            System.out.println("Erro: utilizador não autenticado.");
            return;
        }
        System.out.print("ID da reserva: ");
        int id = lerInteiro();

        String msg = reservaService.cancelarReservaDoHospede(id, userLogado.getIdHospede());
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
