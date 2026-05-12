package services;

import interfaces.Reportable;
import models.Book;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReportService implements Reportable {

    private List<Book> books;

    public ReportService(List<Book> books) {
        this.books = books;
    }

    @Override
    public void generateLoanReport() {

        System.out.println("LOAN REPORT");

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(
                                     "report.csv"))) {

            writer.write(
                    "Title,Author,Loaned,Loan Count\n"
            );

            for (Book book : books) {

                String reportLine =
                        book.getTitle() + "," +
                                book.getAuthor() + "," +
                                book.isLoaned() + "," +
                                book.getLoanCount();

                System.out.println(reportLine);

                writer.write(reportLine);
                writer.newLine();
            }

            System.out.println(
                    "Report exported to report.csv"
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
