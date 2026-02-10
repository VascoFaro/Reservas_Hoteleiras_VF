// ===== io/CsvLoader.java =====
package io;

import model.Hospede;
import model.Quarto;
import model.Reserva;
import model.User;
import repository.HospedeRepository;
import repository.QuartoRepository;
import repository.ReservaRepository;
import repository.UserRepository;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CsvLoader {

    // FP-0004
    // FP-0017
    public void carregarQuartos(String caminho, QuartoRepository repo) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(caminho));
            String linha = br.readLine();
            while (linha != null) {
                linha = linha.trim();
                if (!linha.isEmpty()) {
                    Quarto q = parseQuarto(linha);
                    if (q != null) {
                        repo.adicionar(q);
                    }
                }
                linha = br.readLine();
            }
        } catch (IOException ex) {
            // pode não existir na primeira execução
        } finally {
            fechar(br);
        }
    }

    // FP-0004
    // FP-0017
    public void carregarHospedes(String caminho, HospedeRepository repo) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(caminho));
            String linha = br.readLine();
            while (linha != null) {
                linha = linha.trim();
                if (!linha.isEmpty()) {
                    Hospede h = parseHospede(linha);
                    if (h != null) {
                        repo.adicionar(h);
                    }
                }
                linha = br.readLine();
            }
        } catch (IOException ex) {
            // pode não existir na primeira execução
        } finally {
            fechar(br);
        }
    }

    // FP-0004
    // FP-0017
    public void carregarReservas(String caminho, ReservaRepository repo) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(caminho));
            String linha = br.readLine();
            while (linha != null) {
                linha = linha.trim();
                if (!linha.isEmpty()) {
                    Reserva r = parseReserva(linha);
                    if (r != null) {
                        repo.adicionar(r);
                    }
                }
                linha = br.readLine();
            }
        } catch (IOException ex) {
            // pode não existir na primeira execução
        } finally {
            fechar(br);
        }
    }

    // FP-0004
    // FP-0017
    public void carregarUsers(String caminho, UserRepository repo) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(caminho));
            String linha = br.readLine();
            while (linha != null) {
                linha = linha.trim();
                if (!linha.isEmpty()) {
                    User u = parseUser(linha);
                    if (u != null) {
                        repo.adicionar(u);
                    }
                }
                linha = br.readLine();
            }
        } catch (IOException ex) {
            // pode não existir na primeira execução
        } finally {
            fechar(br);
        }
    }

    // FP-0001
    // FP-0017
    private Quarto parseQuarto(String linha) {
        String[] p = linha.contains(";") ? linha.split(";") : linha.split(",");
        if (p.length < 4) {
            return null;
        }
        if (p[0].trim().equalsIgnoreCase("id")) {
            return null;
        }
        try {
            int id = Integer.parseInt(p[0].trim());
            int numero = Integer.parseInt(p[1].trim());
            int capacidade = Integer.parseInt(p[2].trim());

            String b = p[3].trim();
            boolean ocupado;
            if (b.equals("1")) {
                ocupado = true;
            } else if (b.equals("0")) {
                ocupado = false;
            } else {
                ocupado = Boolean.parseBoolean(b);
            }

            return new Quarto(id, numero, capacidade, ocupado);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    // FP-0002
    // FP-0017
    private Hospede parseHospede(String linha) {
        String[] p = linha.contains(";") ? linha.split(";") : linha.split(",");
        if (p.length < 3) {
            return null;
        }
        if (p[0].trim().equalsIgnoreCase("id")) {
            return null;
        }
        try {
            int id = Integer.parseInt(p[0].trim());
            String nome = p[1].trim();
            String documento = p[2].trim();
            return new Hospede(id, nome, documento);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    // FP-0003
    // FP-0017
    private Reserva parseReserva(String linha) {
        String[] p = linha.contains(";") ? linha.split(";") : linha.split(",");
        if (p.length < 7) {
            return null;
        }
        if (p[0].trim().equalsIgnoreCase("id")) {
            return null;
        }
        try {
            int id = Integer.parseInt(p[0].trim());
            int idQuarto = Integer.parseInt(p[1].trim());
            int idHospede = Integer.parseInt(p[2].trim());
            int numeroHospedes = Integer.parseInt(p[3].trim());
            String dataInicio = p[4].trim();
            String dataFim = p[5].trim();
            boolean ativa = Boolean.parseBoolean(p[6].trim());
            return new Reserva(id, idQuarto, idHospede, numeroHospedes, dataInicio, dataFim, ativa);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    // FP-0017
    private User parseUser(String linha) {
        String[] p = linha.contains(";") ? linha.split(";") : linha.split(",");
        if (p.length < 5) {
            return null;
        }
        if (p[0].trim().equalsIgnoreCase("id")) {
            return null;
        }
        try {
            int id = Integer.parseInt(p[0].trim());
            int idHospede = Integer.parseInt(p[1].trim());
            String email = p[2].trim();
            String pass = p[3].trim();
            boolean isAdmin = Boolean.parseBoolean(p[4].trim());
            return new User(id, idHospede, email, pass, isAdmin);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    // FP-0017
    private void fechar(BufferedReader br) {
        if (br != null) {
            try {
                br.close();
            } catch (IOException ex) {
                // ignorar
            }
        }
    }
}
