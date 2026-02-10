// ===== model/Reserva.java =====
package model;

public class Reserva {
    private int id;
    private int idQuarto;
    private int idHospede;
    private int numeroHospedes;
    private String dataInicio;
    private String dataFim;
    private boolean ativa;

    public Reserva() {
    }

    public Reserva(int id, int idQuarto, int idHospede, int numeroHospedes, String dataInicio, String dataFim, boolean ativa) {
        this.id = id;
        this.idQuarto = idQuarto;
        this.idHospede = idHospede;
        this.numeroHospedes = numeroHospedes;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.ativa = ativa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdQuarto() {
        return idQuarto;
    }

    public void setIdQuarto(int idQuarto) {
        this.idQuarto = idQuarto;
    }

    public int getIdHospede() {
        return idHospede;
    }

    public void setIdHospede(int idHospede) {
        this.idHospede = idHospede;
    }

    public int getNumeroHospedes() {
        return numeroHospedes;
    }

    public void setNumeroHospedes(int numeroHospedes) {
        this.numeroHospedes = numeroHospedes;
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public String getDataFim() {
        return dataFim;
    }

    public void setDataFim(String dataFim) {
        this.dataFim = dataFim;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    // FP-0003
    public String toCsv() {
        return id + "," + idQuarto + "," + idHospede + "," + numeroHospedes + "," + dataInicio + "," + dataFim + "," + ativa;
    }

    // FP-0018
    public String toString() {
        String estado = ativa ? "ATIVA" : "CANCELADA";
        return "ID: " + id + " | QuartoID: " + idQuarto + " | HóspedeID: " + idHospede
                + " | Nº Hóspedes: " + numeroHospedes + " | " + dataInicio + " a " + dataFim + " | " + estado;
    }
}
