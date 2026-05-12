import models.Admin;
import models.Person;
import models.User;
import services.AuthService;
import services.LibraryService;
import services.ReportService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AuthService authService =
                new AuthService();

        LibraryService libraryService =
                new LibraryService();

        System.out.println(
                "===== LIBRARY SYSTEM ====="
        );

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        Person loggedIn =
                authService.login(
                        username,
                        password
                );

        if (loggedIn == null) {

            System.out.println(
                    "Invalid login."
            );

            return;
        }

        loggedIn.displayMenu();

        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                libraryService.displayBooks();
                break;

            case 2:

                if (loggedIn instanceof User) {

                    System.out.print(
                            "Enter Book ID: "
                    );

                    int bookId =
                            scanner.nextInt();

                    libraryService.loanBook(
                            (User) loggedIn,
                            bookId
                    );
                }

                break;

            case 3:

                if (loggedIn instanceof User) {

                    libraryService.viewUserLoans(
                            (User) loggedIn
                    );
                }

                break;

            case 4:

                if (loggedIn instanceof Admin) {

                    ReportService reportService =
                            new ReportService(
                                    libraryService
                                            .getBooks()
                            );

                    reportService
                            .generateLoanReport();
                }

                break;

            default:
                System.out.println(
                        "Invalid option."
                );
        }
    }
}