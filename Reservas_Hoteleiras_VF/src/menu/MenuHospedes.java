// ===== menu/MenuHospedes.java =====
package menu;

import java.util.Scanner;

import model.Hospede;
import service.HospedeService;

public class MenuHospedes {
    private Scanner scanner;
    private HospedeService hospedeService;
    private boolean isAdmin;

    public MenuHospedes(Scanner scanner, HospedeService hospedeService, boolean isAdmin) {
        this.scanner = scanner;
        this.hospedeService = hospedeService;
        this.isAdmin = isAdmin;
    }

    // FP-0012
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
            System.out.println("=== MENU HÓSPEDES (ADMIN) ===");
            System.out.println("1 - Listar hóspedes");
            System.out.println("2 - Procurar por documento");
            System.out.println("3 - Criar hóspede");
            System.out.println("4 - Editar hóspede (por documento)");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");

            opcao = lerInteiro();

            if (opcao == 1) {
                listar();
            } else if (opcao == 2) {
                procurar();
            } else if (opcao == 3) {
                criar();
            } else if (opcao == 4) {
                editar();
            } else if (opcao == 0) {
                System.out.println("A voltar ao menu principal.");
            } else {
                System.out.println("Erro: opção inválida.");
            }
        }
    }

    // FP-0012
    // FP-0018
    private void listar() {
        Hospede[] hospedes = hospedeService.listarHospedes();
        if (hospedes.length == 0) {
            System.out.println("Não há hóspedes cadastrados.");
            return;
        }
        int i = 0;
        while (i < hospedes.length) {
            if (hospedes[i] != null) {
                System.out.println(hospedes[i].toString());
            }
            i++;
        }
    }

    // FP-0012
    // FP-0017
    // FP-0018
    private void procurar() {
        System.out.print("Documento: ");
        String doc = scanner.nextLine().trim();
        Hospede h = hospedeService.procurarPorDocumento(doc);
        if (h == null) {
            System.out.println("Erro: hóspede não encontrado.");
            return;
        }
        System.out.println(h.toString());
    }

    // FP-0012
    // FP-0002
    // FP-0017
    // FP-0018
    private void criar() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Documento: ");
        String doc = scanner.nextLine();

        String msg = hospedeService.criarHospede(nome, doc);
        System.out.println(msg);
    }

    // FP-0012
    // FP-0002
    // FP-0017
    // FP-0018
    private void editar() {
        System.out.print("Documento atual: ");
        String doc = scanner.nextLine();
        System.out.print("Novo nome: ");
        String novoNome = scanner.nextLine();
        System.out.print("Novo documento: ");
        String novoDoc = scanner.nextLine();

        String msg = hospedeService.editarHospedePorDocumento(doc.trim(), novoNome, novoDoc);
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
