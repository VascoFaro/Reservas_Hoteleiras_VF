// ===== service/QuartoService.java =====
package service;

import model.Quarto;
import model.Reserva;
import repository.QuartoRepository;
import repository.ReservaRepository;

import java.time.LocalDate;

public class QuartoService {
    private QuartoRepository quartoRepo;
    private ReservaRepository reservaRepo;

    public QuartoService(QuartoRepository quartoRepo, ReservaRepository reservaRepo) {
        this.quartoRepo = quartoRepo;
        this.reservaRepo = reservaRepo;
    }

    // FP-0011
    // FP-0009
    public Quarto[] listarQuartosTodosAtualizandoOcupacao() {
        atualizarOcupacaoComDataAtual();
        return quartoRepo.listarTodos();
    }

    // FP-0011
    // FP-0009
    public Quarto[] listarQuartosLivres() {
        atualizarOcupacaoComDataAtual();

        Quarto[] todos = quartoRepo.listarTodos();
        int cont = 0;
        int i = 0;
        while (i < todos.length) {
            if (todos[i] != null && !todos[i].isEstaOcupado()) {
                cont++;
            }
            i++;
        }

        Quarto[] livres = new Quarto[cont];
        int j = 0;
        i = 0;
        while (i < todos.length) {
            if (todos[i] != null && !todos[i].isEstaOcupado()) {
                livres[j] = todos[i];
                j++;
            }
            i++;
        }
        return livres;
    }

    // FP-0011
    // FP-0009
    public Quarto[] listarQuartosOcupados() {
        atualizarOcupacaoComDataAtual();

        Quarto[] todos = quartoRepo.listarTodos();
        int cont = 0;
        int i = 0;
        while (i < todos.length) {
            if (todos[i] != null && todos[i].isEstaOcupado()) {
                cont++;
            }
            i++;
        }

        Quarto[] ocupados = new Quarto[cont];
        int j = 0;
        i = 0;
        while (i < todos.length) {
            if (todos[i] != null && todos[i].isEstaOcupado()) {
                ocupados[j] = todos[i];
                j++;
            }
            i++;
        }
        return ocupados;
    }

    // FP-0011
    // FP-0017
    public Quarto obterDetalhesPorNumero(int numero) {
        atualizarOcupacaoComDataAtual();
        return quartoRepo.procurarPorNumero(numero);
    }

    // FP-0013
    // FP-0006
    // FP-0008
    // FP-0017
    public Quarto encontrarMenorQuartoDisponivel(int numeroHospedes, String dataInicio, String dataFim) {
        Quarto[] quartos = quartoRepo.listarTodos();

        Quarto melhor = null;
        int i = 0;
        while (i < quartos.length) {
            Quarto q = quartos[i];
            if (q != null) {
                if (numeroHospedes >= 1 && numeroHospedes <= q.getCapacidade()) {
                    boolean conflita = existeSobreposicaoAtiva(q.getId(), dataInicio, dataFim, -1);
                    if (!conflita) {
                        if (melhor == null) {
                            melhor = q;
                        } else {
                            if (q.getCapacidade() < melhor.getCapacidade()) {
                                melhor = q;
                            } else if (q.getCapacidade() == melhor.getCapacidade() && q.getNumero() < melhor.getNumero()) {
                                melhor = q;
                            }
                        }
                    }
                }
            }
            i++;
        }
        return melhor;
    }

    // FP-0008
    // FP-0017
    public boolean existeSobreposicaoAtiva(int idQuarto, String ini, String fim, int idReservaIgnorar) {
        LocalDate inicio = LocalDate.parse(ini);
        LocalDate finalD = LocalDate.parse(fim);

        Reserva[] reservas = reservaRepo.listarTodos();
        int i = 0;
        while (i < reservas.length) {
            Reserva r = reservas[i];
            if (r != null && r.isAtiva() && r.getIdQuarto() == idQuarto) {
                if (idReservaIgnorar >= 0 && r.getId() == idReservaIgnorar) {
                    i++;
                    continue;
                }

                LocalDate rIni = LocalDate.parse(r.getDataInicio());
                LocalDate rFim = LocalDate.parse(r.getDataFim());

                boolean sobrepoe = !finalD.isBefore(rIni) && !inicio.isAfter(rFim);
                if (sobrepoe) {
                    return true;
                }
            }
            i++;
        }
        return false;
    }

    // FP-0009
    // FP-0017
    public void atualizarOcupacaoComDataAtual() {
        LocalDate hoje = LocalDate.now();

        Quarto[] quartos = quartoRepo.listarTodos();
        Reserva[] reservas = reservaRepo.listarTodos();

        int i = 0;
        while (i < quartos.length) {
            if (quartos[i] != null) {
                quartos[i].setEstaOcupado(false);
            }
            i++;
        }

        i = 0;
        while (i < quartos.length) {
            Quarto q = quartos[i];
            if (q != null) {
                boolean ocupado = false;

                int j = 0;
                while (j < reservas.length) {
                    Reserva r = reservas[j];
                    if (r != null && r.isAtiva() && r.getIdQuarto() == q.getId()) {
                        LocalDate ini = LocalDate.parse(r.getDataInicio());
                        LocalDate fim = LocalDate.parse(r.getDataFim());

                        boolean hojeDentro = (!hoje.isBefore(ini)) && (!hoje.isAfter(fim));
                        if (hojeDentro) {
                            ocupado = true;
                            break;
                        }
                    }
                    j++;
                }

                q.setEstaOcupado(ocupado);
            }
            i++;
        }
    }
}
