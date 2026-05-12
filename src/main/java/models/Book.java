package models;

public class Book {

    private int id;
    private String title;
    private String author;
    private boolean isLoaned;
    private int loanCount;

    public Book(int id, String title, String author,
                boolean isLoaned, int loanCount) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.isLoaned = isLoaned;
        this.loanCount = loanCount;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isLoaned() {
        return isLoaned;
    }

    public void setLoaned(boolean loaned) {
        isLoaned = loaned;
    }

    public int getLoanCount() {
        return loanCount;
    }

    public void incrementLoanCount() {
        loanCount++;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author +
                " | Loaned: " + isLoaned;
    }
}