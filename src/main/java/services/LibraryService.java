package services;

import models.Person;
import models.Book;
import models.Loan;
import models.Admin;
import models.User;
import utils.CSVHandler;
import utils.FilePaths;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private List<Book> books = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    public LibraryService() {
        loadBooks();
        loadLoans();
    }

    private void loadBooks() {

        List<String[]> rows =
                CSVHandler.readCSV(FilePaths.BOOKS);

        for (String[] row : rows) {

            books.add(new Book(
                    Integer.parseInt(row[0]),
                    row[1],
                    row[2],
                    Boolean.parseBoolean(row[3]),
                    Integer.parseInt(row[4])
            ));
        }
    }

    private void loadLoans() {

        List<String[]> rows =
                CSVHandler.readCSV(FilePaths.LOANS);

        for (String[] row : rows) {

            loans.add(new Loan(
                    Integer.parseInt(row[0]),
                    Integer.parseInt(row[1])
            ));
        }
    }

    public void displayBooks() {

        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void loanBook(User user, int bookId) {

        for (Book book : books) {

            if (book.getId() == bookId) {

                if (book.isLoaned()) {

                    System.out.println(
                            "Book already loaned."
                    );
                    return;
                }

                book.setLoaned(true);
                book.incrementLoanCount();

                loans.add(new Loan(user.getId(), bookId));

                saveBooks();
                saveLoans();

                System.out.println(
                        "Book loaned successfully."
                );

                return;
            }
        }

        System.out.println("Book not found.");
    }

    public void viewUserLoans(User user) {

        for (Loan loan : loans) {

            if (loan.getUserId() == user.getId()) {

                for (Book book : books) {

                    if (book.getId() ==
                            loan.getBookId()) {

                        System.out.println(book);
                    }
                }
            }
        }
    }

    private void saveBooks() {

        List<String> lines = new ArrayList<>();

        for (Book book : books) {

            lines.add(
                    book.getId() + "," +
                            book.getTitle() + "," +
                            book.getAuthor() + "," +
                            book.isLoaned() + "," +
                            book.getLoanCount()
            );
        }

        CSVHandler.writeCSV(
                FilePaths.BOOKS,
                lines
        );
    }

    private void saveLoans() {

        List<String> lines = new ArrayList<>();

        for (Loan loan : loans) {
            lines.add(loan.toString());
        }

        CSVHandler.writeCSV(
                FilePaths.LOANS,
                lines
        );
    }

    public List<Book> getBooks() {
        return books;
    }
}
