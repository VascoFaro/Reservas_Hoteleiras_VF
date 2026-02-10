// ===== service/ReservaService.java =====
package service;

import model.Hospede;
import model.Quarto;
import model.Reserva;
import repository.HospedeRepository;
import repository.QuartoRepository;
import repository.ReservaRepository;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ReservaService {
    private ReservaRepository reservaRepo;
    private QuartoRepository quartoRepo;
    private HospedeRepository hospedeRepo;
    private QuartoService quartoService;

    public ReservaService(ReservaRepository reservaRepo, QuartoRepository quartoRepo, HospedeRepository hospedeRepo, QuartoService quartoService) {
        this.reservaRepo = reservaRepo;
        this.quartoRepo = quartoRepo;
        this.hospedeRepo = hospedeRepo;
        this.quartoService = quartoService;
    }

    // FP-0013
    // FP-0006
    // FP-0007
    // FP-0008
    // FP-0017
    // FP-0018
    public String criarReservaParaHospedeId(int idHospede, int numeroHospedes, String dataInicio, String dataFim) {
        Hospede hospede = hospedeRepo.procurarPorId(idHospede);
        if (hospede == null) {
            return "Erro: hóspede não encontrado.";
        }

        String erroDatas = validarDatas(dataInicio, dataFim);
        if (erroDatas != null) {
            return erroDatas;
        }

        Quarto quarto = quartoService.encontrarMenorQuartoDisponivel(numeroHospedes, dataInicio, dataFim);
        if (quarto == null) {
            return "Erro: não existe quarto disponível para esses dados.";
        }

        if (numeroHospedes < 1 || numeroHospedes > quarto.getCapacidade()) {
            return "Erro: número de hóspedes deve estar entre 1 e a capacidade do quarto.";
        }

        Reserva nova = new Reserva();
        nova.setId(reservaRepo.proximoId());
        nova.setIdQuarto(quarto.getId());
        nova.setIdHospede(hospede.getId());
        nova.setNumeroHospedes(numeroHospedes);
        nova.setDataInicio(dataInicio);
        nova.setDataFim(dataFim);
        nova.setAtiva(true);

        boolean ok = reservaRepo.adicionar(nova);
        if (!ok) {
            return "Erro: limite de reservas atingido.";
        }

        // FP-0009
        quartoService.atualizarOcupacaoComDataAtual();

        return "Sucesso: reserva criada com ID " + nova.getId() + " no quarto número " + quarto.getNumero() + ".";
    }

    // FP-0013
    // FP-0006
    // FP-0007
    // FP-0008
    // FP-0017
    // FP-0018
    public String criarReservaPorDocumentoHospede(String documentoHospede, int numeroHospedes, String dataInicio, String dataFim) {
        Hospede hospede = hospedeRepo.procurarPorDocumento(documentoHospede);
        if (hospede == null) {
            return "Erro: hóspede não encontrado pelo documento.";
        }
        return criarReservaParaHospedeId(hospede.getId(), numeroHospedes, dataInicio, dataFim);
    }

    // FP-0014
    public Reserva[] listarReservasTodas() {
        return reservaRepo.listarTodos();
    }

    // FP-0014
    // FP-0017
    public Reserva[] listarReservasPorQuartoNumero(int numeroQuarto) {
        Quarto quarto = quartoRepo.procurarPorNumero(numeroQuarto);
        if (quarto == null) {
            return new Reserva[0];
        }
        return reservaRepo.listarPorQuarto(quarto.getId());
    }

    // FP-0014
    // FP-0017
    public Reserva[] listarReservasPorHospedeId(int idHospede) {
        return reservaRepo.listarPorHospede(idHospede);
    }

    // FP-0014
    // FP-0017
    public Reserva[] listarReservasPorDocumentoHospede(String documento) {
        Hospede hospede = hospedeRepo.procurarPorDocumento(documento);
        if (hospede == null) {
            return new Reserva[0];
        }
        return reservaRepo.listarPorHospede(hospede.getId());
    }

    // FP-0014
    // FP-0017
    // FP-0018
    public Reserva[] listarReservasPorQuartoNumeroPresentesOuFuturas(int numeroQuarto) {
        Reserva[] todas = listarReservasPorQuartoNumero(numeroQuarto);
        return filtrarPresentesOuFuturas(todas);
    }

    // FP-0014
    // FP-0017
    // FP-0018
    public Reserva[] listarReservasPorHospedeIdPresentesOuFuturas(int idHospede) {
        Reserva[] todas = listarReservasPorHospedeId(idHospede);
        return filtrarPresentesOuFuturas(todas);
    }

    // FP-0014
    // FP-0017
    // FP-0018
    public Reserva[] listarReservasPorDocumentoHospedePresentesOuFuturas(String documento) {
        Reserva[] todas = listarReservasPorDocumentoHospede(documento);
        return filtrarPresentesOuFuturas(todas);
    }

    // FP-0014
    // FP-0017
    private Reserva[] filtrarPresentesOuFuturas(Reserva[] reservas) {
        if (reservas == null || reservas.length == 0) {
            return new Reserva[0];
        }

        LocalDate hoje = LocalDate.now();

        int cont = 0;
        int i = 0;
        while (i < reservas.length) {
            Reserva r = reservas[i];
            if (r != null) {
                LocalDate fim = parseData(r.getDataFim());
                if (fim != null) {
                    boolean presenteOuFutura = !fim.isBefore(hoje);
                    if (presenteOuFutura) {
                        cont++;
                    }
                }
            }
            i++;
        }

        Reserva[] resultado = new Reserva[cont];
        int j = 0;
        i = 0;
        while (i < reservas.length) {
            Reserva r = reservas[i];
            if (r != null) {
                LocalDate fim = parseData(r.getDataFim());
                if (fim != null) {
                    boolean presenteOuFutura = !fim.isBefore(hoje);
                    if (presenteOuFutura) {
                        resultado[j] = r;
                        j++;
                    }
                }
            }
            i++;
        }

        return resultado;
    }

    // FP-0015
    // FP-0006
    // FP-0007
    // FP-0008
    // FP-0017
    // FP-0018
    public String editarReserva(int idReserva, int novoNumeroHospedes, String novaDataInicio, String novaDataFim) {
        Reserva existente = reservaRepo.procurarPorId(idReserva);
        if (existente == null) {
            return "Erro: reserva não encontrada.";
        }
        if (!existente.isAtiva()) {
            return "Erro: não é possível editar uma reserva cancelada.";
        }

        String erroDatas = validarDatas(novaDataInicio, novaDataFim);
        if (erroDatas != null) {
            return erroDatas;
        }

        Quarto quarto = quartoRepo.procurarPorId(existente.getIdQuarto());
        if (quarto == null) {
            return "Erro: quarto da reserva não existe.";
        }

        if (novoNumeroHospedes < 1 || novoNumeroHospedes > quarto.getCapacidade()) {
            return "Erro: número de hóspedes deve estar entre 1 e a capacidade do quarto.";
        }

        boolean conflita = quartoService.existeSobreposicaoAtiva(quarto.getId(), novaDataInicio, novaDataFim, existente.getId());
        if (conflita) {
            return "Erro: já existe outra reserva ativa nesse quarto que se sobrepõe às datas.";
        }

        existente.setNumeroHospedes(novoNumeroHospedes);
        existente.setDataInicio(novaDataInicio);
        existente.setDataFim(novaDataFim);

        boolean ok = reservaRepo.atualizar(existente);
        if (!ok) {
            return "Erro: não foi possível atualizar a reserva.";
        }

        // FP-0009
        quartoService.atualizarOcupacaoComDataAtual();

        return "Sucesso: reserva atualizada.";
    }

    // FP-0016
    // FP-0017
    // FP-0018
    public String cancelarReserva(int idReserva) {
        Reserva existente = reservaRepo.procurarPorId(idReserva);
        if (existente == null) {
            return "Erro: reserva não encontrada.";
        }
        if (!existente.isAtiva()) {
            return "Aviso: reserva já estava cancelada.";
        }

        existente.setAtiva(false);
        boolean ok = reservaRepo.atualizar(existente);
        if (!ok) {
            return "Erro: não foi possível cancelar a reserva.";
        }

        // FP-0009
        quartoService.atualizarOcupacaoComDataAtual();

        return "Sucesso: reserva cancelada.";
    }

    // FP-0016
    // FP-0017
    // FP-0018
    public String cancelarReservaDoHospede(int idReserva, int idHospede) {
        Reserva existente = reservaRepo.procurarPorId(idReserva);
        if (existente == null) {
            return "Erro: reserva não encontrada.";
        }
        if (existente.getIdHospede() != idHospede) {
            return "Erro: essa reserva não pertence a este hóspede.";
        }
        return cancelarReserva(idReserva);
    }

    // FP-0011
    // FP-0009
    // FP-0017
    // FP-0018
    public String obterInfoOcupacaoHojePorNumeroQuarto(int numeroQuarto) {
        Quarto quarto = quartoRepo.procurarPorNumero(numeroQuarto);
        if (quarto == null) {
            return "Erro: quarto não encontrado.";
        }

        LocalDate hoje = LocalDate.now();
        Reserva[] reservas = reservaRepo.listarTodos();

        int i = 0;
        while (i < reservas.length) {
            Reserva r = reservas[i];
            if (r != null && r.isAtiva() && r.getIdQuarto() == quarto.getId()) {
                LocalDate ini = LocalDate.parse(r.getDataInicio());
                LocalDate fim = LocalDate.parse(r.getDataFim());

                boolean hojeDentro = (!hoje.isBefore(ini)) && (!hoje.isAfter(fim));
                if (hojeDentro) {
                    Hospede h = hospedeRepo.procurarPorId(r.getIdHospede());
                    if (h == null) {
                        return "Ocupado hoje (reserva ID " + r.getId() + "), mas hóspede não encontrado.";
                    }
                    return "Ocupado hoje por: " + h.getNome() + " (Doc: " + h.getDocumento() + ") | Reserva ID: " + r.getId()
                            + " | " + r.getDataInicio() + " a " + r.getDataFim();
                }
            }
            i++;
        }

        return "Livre hoje (sem reserva ativa para a data atual).";
    }

    // FP-0007
    // FP-0017
    private String validarDatas(String dataInicio, String dataFim) {
        LocalDate ini = parseData(dataInicio);
        LocalDate fim = parseData(dataFim);

        if (ini == null || fim == null) {
            return "Erro: datas devem estar no formato YYYY-MM-DD.";
        }
        if (ini.isAfter(fim)) {
            return "Erro: data início deve ser menor ou igual à data fim.";
        }
        return null;
    }

    // FP-0007
    // FP-0017
    private LocalDate parseData(String texto) {
        if (texto == null) {
            return null;
        }
        try {
            return LocalDate.parse(texto.trim());
        } catch (DateTimeParseException ex) {
            return null;
        }
    }
}
