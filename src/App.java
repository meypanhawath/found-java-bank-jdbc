import controller.AccountController;
import model.Account;
import model.db.DatabaseConnection;
import model.repository.AccountRepository;
import model.service.AccountService;

import java.sql.Connection;
import java.util.Scanner;

public class App {

    private static final AccountRepository repository = new AccountRepository(DatabaseConnection.getInstance());
    private static final AccountService serviced = new AccountService(repository);
    private static final AccountController controller = new AccountController(view, service);

    public static void main(String[] args) {



        Scanner input = new Scanner(System.in);

        while(true) {
            System.out.println("""
                    1, Create account
                    2, Find account by ID
                    3, Transfer balance
                    4, View transaction details
                    0, Exit
                    """);
            System.out.print("👉 Enter option: ");
            int opt = Integer.parseInt(input.nextLine());

            if (opt == 0 ) break;
        }
    }
}
