package view;

import model.Account;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.Scanner;

public class AccountView {

    private static final Scanner input = new Scanner(System.in);

    public Account showAccountCreation() {
        System.out.print("Enter Account Name: ");
        String name = input.nextLine();
        System.out.print("Enter Balance: ");
        Double balance = Double.parseDouble(input.nextLine());

        return new Account(name, balance);
    }

    public String EnterID() {
        System.out.print("Enter Account ID: ");
        return Integer.parseInt(input.nextLine());
    }

    public void showAccountDetails(Account account) {
        Table table = new Table(
                3,
                BorderStyle.UNICODE_BOX_DOUBLE_BORDER);
        table.addCell("Account Detail ", 3);
    }


}
