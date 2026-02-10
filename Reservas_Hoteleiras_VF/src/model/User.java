// ===== model/User.java =====
package model;

public class User {
    private int id;
    private int idHospede;
    private String email;
    private String password;
    private boolean isAdmin;

    public User() {
    }

    public User(int id, int idHospede, String email, String password, boolean isAdmin) {
        this.id = id;
        this.idHospede = idHospede;
        this.email = email;
        this.password = password;
        this.isAdmin = isAdmin;
    }

    public int getId() {
        return id;
    }

    public int getIdHospede() {
        return idHospede;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIdHospede(int idHospede) {
        this.idHospede = idHospede;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    // FP-0017
    public String toCsv() {
        return id + "," + idHospede + "," + email + "," + password + "," + isAdmin;
    }

    // FP-0018
    public String toString() {
        return "UserID: " + id + " | HospedeID: " + idHospede + " | Email: " + email + " | Admin: " + (isAdmin ? "SIM" : "NÃO");
    }
}
