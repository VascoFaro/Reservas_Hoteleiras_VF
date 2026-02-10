// ===== menu/MenuQuartos.java =====
package menu;

import java.util.Scanner;

import model.Quarto;
import model.Reserva;
import service.QuartoService;
import service.ReservaService;

public class MenuQuartos {
    private Scanner scanner;
    private QuartoService quartoService;
    private ReservaService reservaService;
    private boolean isAdmin;

    public MenuQuartos(Scanner scanner, QuartoService quartoService, ReservaService reservaService, boolean isAdmin) {
        this.scanner = scanner;
        this.quartoService = quartoService;
        this.reservaService = reservaService;
        this.isAdmin = isAdmin;
    }

    // FP-0011
    // FP-0010
    // FP-0017
    // FP-0018
    public void executar() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println();
            System.out.println("=== MENU QUARTOS (" + (isAdmin ? "ADMIN" : "HÓSPEDE") + ") ===");

            if (isAdmin) {
                System.out.println("1 - Listar todos");
                System.out.println("2 - Listar livres");
                System.out.println("3 - Listar ocupados (com ocupação de hoje)");
                System.out.println("4 - Ver detalhes por número (ocupação de hoje)");
                System.out.println("5 - Listar reservas de um quarto (todas)");
                System.out.println("0 - Voltar");
            } else {
                System.out.println("1 - Listar quartos livres");
                System.out.println("2 - Ver detalhes por número");
                System.out.println("0 - Voltar");
            }

            System.out.print("Opção: ");
            opcao = lerInteiro();

            if (isAdmin) {
                if (opcao == 1) {
                    listarTodos();
                } else if (opcao == 2) {
                    listarLivres();
                } else if (opcao == 3) {
                    listarOcupadosComOcupacaoHoje();
                } else if (opcao == 4) {
                    verDetalhesAdmin();
                } else if (opcao == 5) {
                    listarReservasDoQuartoTodas();
                } else if (opcao == 0) {
                    System.out.println("A voltar ao menu principal.");
                } else {
                    System.out.println("Erro: opção inválida.");
                }
            } else {
                if (opcao == 1) {
                    listarLivresHospede();
                } else if (opcao == 2) {
                    verDetalhesHospede();
                } else if (opcao == 0) {
                    System.out.println("A voltar ao menu principal.");
                } else {
                    System.out.println("Erro: opção inválida.");
                }
            }
        }
    }

    // FP-0011
    // FP-0018
    private void listarTodos() {
        Quarto[] quartos = quartoService.listarQuartosTodosAtualizandoOcupacao();
        if (quartos.length == 0) {
            System.out.println("Não há quartos carregados (verifique quartos.csv).");
            return;
        }
        int i = 0;
        while (i < quartos.length) {
            if (quartos[i] != null) {
                System.out.println(quartos[i].toStringDetalhado());
            }
            i++;
        }
    }

    // FP-0011
    // FP-0018
    private void listarLivres() {
        Quarto[] todos = quartoService.listarQuartosTodosAtualizandoOcupacao();
        if (todos.length == 0) {
            System.out.println("Não há quartos carregados (verifique quartos.csv).");
            return;
        }

        Quarto[] livres = quartoService.listarQuartosLivres();
        if (livres.length == 0) {
            System.out.println("Não há quartos livres no momento.");
            return;
        }

        int i = 0;
        while (i < livres.length) {
            if (livres[i] != null) {
                System.out.println(livres[i].toStringDetalhado());
            }
            i++;
        }
    }

    // FP-0011
    // FP-0009
    // FP-0017
    // FP-0018
    private void listarOcupadosComOcupacaoHoje() {
        Quarto[] todos = quartoService.listarQuartosTodosAtualizandoOcupacao();
        if (todos.length == 0) {
            System.out.println("Não há quartos carregados (verifique quartos.csv).");
            return;
        }

        Quarto[] ocupados = quartoService.listarQuartosOcupados();
        if (ocupados.length == 0) {
            System.out.println("Não há quartos ocupados no momento.");
            return;
        }

        int i = 0;
        while (i < ocupados.length) {
            Quarto q = ocupados[i];
            if (q != null) {
                System.out.println(q.toStringDetalhado());
                String ocupacao = reservaService.obterInfoOcupacaoHojePorNumeroQuarto(q.getNumero());
                System.out.println("Ocupação: " + ocupacao);
                System.out.println("----------------------------------------");
            }
            i++;
        }
    }

    // FP-0011
    // FP-0017
    // FP-0018
    private void verDetalhesAdmin() {
        System.out.print("Número do quarto: ");
        int numero = lerInteiro();

        Quarto q = quartoService.obterDetalhesPorNumero(numero);
        if (q == null) {
            System.out.println("Erro: quarto não encontrado.");
            return;
        }

        System.out.println(q.toStringDetalhado());
        String ocupacao = reservaService.obterInfoOcupacaoHojePorNumeroQuarto(numero);
        System.out.println("Ocupação: " + ocupacao);
    }

    // FP-0011
    // FP-0014
    // FP-0017
    // FP-0018
    private void listarReservasDoQuartoTodas() {
        System.out.print("Número do quarto: ");
        int numero = lerInteiro();

        Reserva[] reservas = reservaService.listarReservasPorQuartoNumero(numero);
        if (reservas.length == 0) {
            System.out.println("Não há reservas para esse quarto (ou quarto não existe).");
            return;
        }

        System.out.println("Reservas do quarto número " + numero + " (todas):");
        int i = 0;
        while (i < reservas.length) {
            if (reservas[i] != null) {
                System.out.println(reservas[i].toString());
            }
            i++;
        }
    }

    // FP-0011
    // FP-0017
    // FP-0018
    private void listarLivresHospede() {
        Quarto[] todos = quartoService.listarQuartosTodosAtualizandoOcupacao();
        if (todos.length == 0) {
            System.out.println("Não há quartos carregados (verifique quartos.csv).");
            return;
        }

        Quarto[] livres = quartoService.listarQuartosLivres();
        if (livres.length == 0) {
            System.out.println("Não há quartos livres no momento.");
            return;
        }

        int i = 0;
        while (i < livres.length) {
            if (livres[i] != null) {
                System.out.println(livres[i].toStringDetalhado());
            }
            i++;
        }
    }

    // FP-0011
    // FP-0017
    // FP-0018
    private void verDetalhesHospede() {
        System.out.print("Número do quarto: ");
        int numero = lerInteiro();
        Quarto q = quartoService.obterDetalhesPorNumero(numero);
        if (q == null) {
            System.out.println("Erro: quarto não encontrado.");
            return;
        }
        System.out.println(q.toStringDetalhado());
        System.out.println("Nota: no modo hóspede não é possível ver quem reservou.");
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
