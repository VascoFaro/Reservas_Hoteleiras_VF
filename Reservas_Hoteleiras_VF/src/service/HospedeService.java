// ===== service/HospedeService.java =====
package service;

import model.Hospede;
import repository.HospedeRepository;

public class HospedeService {
    private HospedeRepository hospedeRepo;

    public HospedeService(HospedeRepository hospedeRepo) {
        this.hospedeRepo = hospedeRepo;
    }

    // FP-0012
    public Hospede[] listarHospedes() {
        return hospedeRepo.listarTodos();
    }

    // FP-0012
    // FP-0017
    public Hospede procurarPorDocumento(String documento) {
        return hospedeRepo.procurarPorDocumento(documento);
    }

    // FP-0002
    // FP-0012
    // FP-0017
    // FP-0018
    public String criarHospede(String nome, String documento) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: nome é obrigatório.";
        }
        if (documento == null || documento.trim().isEmpty()) {
            return "Erro: documento é obrigatório.";
        }

        Hospede existente = hospedeRepo.procurarPorDocumento(documento.trim());
        if (existente != null) {
            return "Erro: já existe hóspede com esse documento.";
        }

        Hospede novo = new Hospede();
        novo.setId(hospedeRepo.proximoId());
        novo.setNome(nome.trim());
        novo.setDocumento(documento.trim());

        boolean ok = hospedeRepo.adicionar(novo);
        if (!ok) {
            return "Erro: limite de hóspedes atingido.";
        }

        return "Sucesso: hóspede criado com ID " + novo.getId() + ".";
    }

    // FP-0012
    // FP-0002
    // FP-0017
    // FP-0018
    public String editarHospedePorDocumento(String documento, String novoNome, String novoDocumento) {
        Hospede hospede = hospedeRepo.procurarPorDocumento(documento);
        if (hospede == null) {
            return "Erro: hóspede não encontrado.";
        }

        if (novoNome == null || novoNome.trim().isEmpty()) {
            return "Erro: novo nome é obrigatório.";
        }
        if (novoDocumento == null || novoDocumento.trim().isEmpty()) {
            return "Erro: novo documento é obrigatório.";
        }

        Hospede outro = hospedeRepo.procurarPorDocumento(novoDocumento.trim());
        if (outro != null && outro.getId() != hospede.getId()) {
            return "Erro: já existe outro hóspede com esse documento.";
        }

        hospede.setNome(novoNome.trim());
        hospede.setDocumento(novoDocumento.trim());

        boolean ok = hospedeRepo.atualizar(hospede);
        if (!ok) {
            return "Erro: não foi possível atualizar o hóspede.";
        }

        return "Sucesso: hóspede atualizado.";
    }
}
