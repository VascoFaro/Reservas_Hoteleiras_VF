// ===== Main.java =====
import java.util.Scanner;

import io.CsvLoader;
import io.CsvSaver;
import menu.MenuAuth;
import model.User;
import repository.HospedeRepository;
import repository.QuartoRepository;
import repository.ReservaRepository;
import repository.UserRepository;
import service.AuthService;
import service.HospedeService;
import service.QuartoService;
import service.ReservaService;
import service.UserService;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        QuartoRepository quartoRepo = new QuartoRepository(200);
        HospedeRepository hospedeRepo = new HospedeRepository(1000);
        ReservaRepository reservaRepo = new ReservaRepository(1000);
        UserRepository userRepo = new UserRepository(1000);

        CsvLoader loader = new CsvLoader();
        CsvSaver saver = new CsvSaver();

        // FP-0004
        loader.carregarQuartos("quartos.csv", quartoRepo);
        // FP-0004
        loader.carregarHospedes("hospedes.csv", hospedeRepo);
        // FP-0004
        loader.carregarReservas("reservas.csv", reservaRepo);
        // FP-0004
        loader.carregarUsers("users.csv", userRepo);

        QuartoService quartoService = new QuartoService(quartoRepo, reservaRepo);
        HospedeService hospedeService = new HospedeService(hospedeRepo);
        ReservaService reservaService = new ReservaService(reservaRepo, quartoRepo, hospedeRepo, quartoService);
        UserService userService = new UserService(userRepo, hospedeRepo, reservaRepo);

        AuthService authService = new AuthService(userRepo, hospedeRepo);
        // FP-0017
        // FP-0018
        authService.garantirAdminPadraoSeNecessario();

        MenuAuth menuAuth = new MenuAuth(scanner, authService, quartoService, hospedeService, reservaService, userService);

        // FP-0010
        menuAuth.executar();

        // FP-0005
        saver.guardarHospedes("hospedes.csv", hospedeRepo);
        // FP-0005
        saver.guardarReservas("reservas.csv", reservaRepo);
        // FP-0005
        saver.guardarUsers("users.csv", userRepo);

        scanner.close();
    }
}
